package defpackage;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
public final class q3a implements f4a {
    public static long e0 = -1;
    public static boolean f0;
    public boolean A;
    public volatile long C;
    public boolean D;
    public boolean E;
    public long F;
    public long G;
    public long H;
    public int I;
    public int J;
    public int K;
    public long L;
    public long M;
    public int N;
    public volatile long O;
    public long P;
    public long Q;
    public long R;
    public long S;
    public long T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final k4a a;
    public int a0;
    public final long b;
    public int b0;
    public final int c;
    public boolean c0;
    public final int d;
    public long d0;
    public final byte e;
    public final r3a f;
    public final f3a g;
    public final f3a h;
    public volatile MediaCodec n;
    public MediaCodec o;
    public AudioRecord p;
    public Surface q;
    public Thread r;
    public Thread s;
    public h3a t;
    public h3a u;
    public volatile boolean v;
    public volatile boolean w;
    public volatile boolean x;
    public boolean y;
    public int z;
    public final AtomicBoolean i = new AtomicBoolean();
    public final ArrayList j = new ArrayList();
    public final AudioTimestamp k = new AudioTimestamp();
    public final long[] l = new long[256];
    public final long[] m = new long[256];
    public volatile long B = Long.MAX_VALUE;

    public q3a(k4a k4aVar, long j, int i, int i2, int i3, r3a r3aVar, f3a f3aVar, f3a f3aVar2) {
        this.a = k4aVar;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = r3aVar;
        this.g = f3aVar;
        this.h = f3aVar2;
    }

    public static MediaFormat c(int i, int i2, int i3) {
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", i2);
        createVideoFormat.setInteger("frame-rate", i3);
        createVideoFormat.setInteger("i-frame-interval", 1);
        return createVideoFormat;
    }

    public static int f(MediaFormat mediaFormat) {
        int remaining;
        int i = 0;
        if (!mediaFormat.containsKey("prepend-sps-pps-to-idr-frames") || mediaFormat.getInteger("prepend-sps-pps-to-idr-frames") != 1) {
            return 0;
        }
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
        ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
        if (byteBuffer == null) {
            remaining = 0;
        } else {
            remaining = byteBuffer.remaining();
        }
        if (byteBuffer2 != null) {
            i = byteBuffer2.remaining();
        }
        return remaining + i;
    }

    public static String m(long j, long j2) {
        if (j == Long.MIN_VALUE) {
            return "n/a";
        }
        return j + ".." + j2;
    }

    public final void a() {
        int minBufferSize = AudioRecord.getMinBufferSize(48000, 16, 2);
        if (minBufferSize > 0) {
            int max = Math.max(minBufferSize << 2, 16384);
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 48000, 1);
            createAudioFormat.setInteger("aac-profile", 2);
            createAudioFormat.setInteger("bitrate", 64000);
            createAudioFormat.setInteger("max-input-size", max);
            this.o = MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.f.b("audio encoder configure: codec=" + this.o.getName() + ", format=" + createAudioFormat + ", minBufferSize=" + minBufferSize + ", audioBufferSize=" + max);
            this.o.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            AudioRecord audioRecord = new AudioRecord(5, 48000, 16, 2, max);
            this.p = audioRecord;
            if (audioRecord.getState() == 1) {
                return;
            }
            wzb.b("Unable to initialize AudioRecord");
            return;
        }
        wzb.b("Unsupported audio recording configuration");
    }

    public final void b() {
        MediaFormat c = c(this.c, this.d, this.e);
        this.n = MediaCodec.createEncoderByType("video/avc");
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.n.getCodecInfo().getCapabilitiesForType("video/avc").getVideoCapabilities();
        int i = this.c;
        if (videoCapabilities.isSizeSupported(i, i)) {
            int i2 = this.c;
            if (videoCapabilities.areSizeAndRateSupported(i2, i2, this.e)) {
                r3a r3aVar = this.f;
                r3aVar.b("video encoder configure: codec=" + this.n.getName() + ", format=" + c);
                this.n.configure(c, (Surface) null, (MediaCrypto) null, 1);
                this.q = this.n.createInputSurface();
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Video encoder does not support ");
        sb.append(this.c);
        sb.append("x");
        sb.append(this.c);
        sb.append(" at ");
        nn6.o(cyb.h(sb, this.e, " fps"));
    }

    public final boolean d(MediaCodec.BufferInfo bufferInfo, long j) {
        ByteBuffer outputBuffer;
        int dequeueOutputBuffer = this.o.dequeueOutputBuffer(bufferInfo, j);
        boolean z = false;
        while (true) {
            boolean z2 = true;
            if (dequeueOutputBuffer < 0) {
                break;
            }
            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0 && (outputBuffer = this.o.getOutputBuffer(dequeueOutputBuffer)) != null && !this.x) {
                if (bufferInfo.presentationTimeUs >= this.B) {
                    this.Z++;
                    this.a0++;
                } else if (this.c0) {
                    this.J++;
                    this.H += bufferInfo.size;
                    o(false, bufferInfo);
                    x(false, outputBuffer, bufferInfo);
                } else {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                    int position = outputBuffer.position();
                    int limit = outputBuffer.limit();
                    try {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        allocateDirect.put(outputBuffer).flip();
                        outputBuffer.limit(limit);
                        outputBuffer.position(position);
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                        this.j.add(new p3a(allocateDirect, bufferInfo2));
                        long j2 = this.O;
                        if (j2 != Long.MIN_VALUE && bufferInfo.presentationTimeUs >= j2) {
                            e(j2, false);
                        }
                    } catch (Throwable th) {
                        outputBuffer.limit(limit);
                        outputBuffer.position(position);
                        throw th;
                    }
                }
            }
            if ((bufferInfo.flags & 4) == 0) {
                z2 = false;
            }
            z |= z2;
            this.o.releaseOutputBuffer(dequeueOutputBuffer, false);
            dequeueOutputBuffer = this.o.dequeueOutputBuffer(bufferInfo, 0L);
        }
        if (dequeueOutputBuffer == -2) {
            u(this.o.getOutputFormat(), false);
        }
        if (z && !this.c0 && this.O != Long.MIN_VALUE) {
            e(this.O, true);
        }
        return z;
    }

    public final void e(long j, boolean z) {
        ArrayList arrayList = this.j;
        if (!arrayList.isEmpty()) {
            int i = 0;
            while (true) {
                if (i < arrayList.size()) {
                    if (((p3a) arrayList.get(i)).b.presentationTimeUs >= j) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i < 0) {
                if (!z) {
                    return;
                }
                i = arrayList.size() - 1;
            } else if (i > 0 && j - ((p3a) arrayList.get(i - 1)).b.presentationTimeUs <= ((p3a) arrayList.get(i)).b.presentationTimeUs - j) {
                i--;
            }
            for (int i2 = 0; i2 < i; i2++) {
                this.Z++;
            }
            p3a p3aVar = (p3a) arrayList.get(i);
            this.d0 = p3aVar.b.presentationTimeUs - j;
            while (i < arrayList.size()) {
                p3a p3aVar2 = (p3a) arrayList.get(i);
                ByteBuffer byteBuffer = p3aVar2.a;
                MediaCodec.BufferInfo bufferInfo = p3aVar2.b;
                this.J++;
                this.H += bufferInfo.size;
                o(false, bufferInfo);
                x(false, byteBuffer, bufferInfo);
                i++;
            }
            arrayList.clear();
            this.c0 = true;
            StringBuilder o = wz8.o(j, "A/V start aligned: videoPtsUs=", ", audioPtsUs=");
            o.append(p3aVar.b.presentationTimeUs);
            o.append(", deltaUs=");
            o.append(this.d0);
            this.f.b(o.toString());
        }
    }

    public final boolean g() {
        if (this.O != Long.MIN_VALUE && this.P != Long.MIN_VALUE && this.Q != Long.MIN_VALUE && this.R != Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public final void h(Thread thread, long j) {
        if (thread != null) {
            try {
                thread.join(j);
                if (thread.isAlive()) {
                    r3a r3aVar = this.f;
                    r3aVar.b("encoder thread did not stop: " + thread.getName());
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void i() {
        synchronized (this) {
            if (this.t != null && !this.v) {
                h3a h3aVar = this.t;
                this.t = null;
                this.f.b("audio capture ready; waiting for common A/V start frame");
                h3aVar.run();
            }
        }
    }

    public final void j(long j, long j2) {
        long j3 = this.C;
        int i = (int) (j3 % 256);
        this.l[i] = j;
        this.m[i] = j2;
        this.C = j3 + 1;
        synchronized (this) {
            if (this.u != null && !this.v) {
                h3a h3aVar = this.u;
                this.u = null;
                this.f.b("first synchronized video frame submitted");
                h3aVar.run();
            }
        }
    }

    public final void k() {
        boolean z;
        synchronized (this) {
            z = true;
            int i = this.z - 1;
            this.z = i;
            if (!this.A || i != 0) {
                z = false;
            }
            if (z) {
                this.A = false;
            }
        }
        if (z) {
            this.f.b("deferred codec release: encoder threads exited");
            p();
        }
    }

    public final synchronized Surface l() {
        if (this.D) {
            return this.q;
        }
        s();
        long nanoTime = System.nanoTime();
        try {
            b();
            a();
            this.n.start();
            this.D = true;
            r3a r3aVar = this.f;
            r3aVar.b("codecs prepared: video=" + this.n.getName() + ", audio=" + this.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
            return this.q;
        } catch (IOException | RuntimeException e) {
            p();
            throw e;
        }
    }

    public final void n(long j) {
        int i;
        long j2 = this.C;
        long max = Math.max(0L, j2 - 256);
        do {
            j2--;
            if (j2 >= max) {
                i = (int) (j2 % 256);
            } else {
                return;
            }
        } while (this.l[i] != j);
        long nanoTime = System.nanoTime() - this.m[i];
        this.K++;
        this.L += nanoTime;
        this.M = Math.max(this.M, nanoTime);
        if (this.K % 30 == 0) {
            this.f.b("codec latency: average=" + ((((float) this.L) / this.K) / 1000000.0f) + " ms, max=" + (((float) this.M) / 1000000.0f) + " ms");
        }
    }

    public final void o(boolean z, MediaCodec.BufferInfo bufferInfo) {
        long j = bufferInfo.presentationTimeUs;
        if (z) {
            if (this.O == Long.MIN_VALUE) {
                this.O = j;
            }
            long j2 = this.P;
            if (j2 != Long.MIN_VALUE && j < j2) {
                this.V++;
            }
            this.P = Math.max(j2, j);
            if ((bufferInfo.flags & 1) != 0) {
                this.U++;
                long j3 = this.S;
                if (j3 != Long.MIN_VALUE) {
                    this.T = Math.max(this.T, j - j3);
                }
                this.S = j;
                return;
            }
            return;
        }
        if (this.Q == Long.MIN_VALUE) {
            this.Q = j;
        }
        long j4 = this.R;
        if (j4 != Long.MIN_VALUE && j < j4) {
            this.W++;
        }
        this.R = Math.max(j4, j);
    }

    public final void p() {
        this.D = false;
        this.E = false;
        this.t = null;
        this.u = null;
        AudioRecord audioRecord = this.p;
        if (audioRecord != null) {
            audioRecord.release();
            this.p = null;
        }
        Surface surface = this.q;
        if (surface != null) {
            surface.release();
            this.q = null;
        }
        MediaCodec mediaCodec = this.n;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (IllegalStateException unused) {
            }
            mediaCodec.release();
        }
        MediaCodec mediaCodec2 = this.o;
        if (mediaCodec2 != null) {
            try {
                mediaCodec2.stop();
            } catch (IllegalStateException unused2) {
            }
            mediaCodec2.release();
        }
        this.o = null;
        this.n = null;
        this.s = null;
        this.r = null;
    }

    public final void q(RuntimeException runtimeException) {
        String str;
        if (runtimeException instanceof MediaCodec.CodecException) {
            MediaCodec.CodecException codecException = (MediaCodec.CodecException) runtimeException;
            str = ": diagnostic=" + codecException.getDiagnosticInfo() + ", recoverable=" + codecException.isRecoverable() + ", transient=" + codecException.isTransient();
        } else {
            str = "";
        }
        this.f.a("codec error".concat(str), runtimeException);
        if (this.i.compareAndSet(false, true)) {
            this.g.a(runtimeException);
        }
    }

    public final long r() {
        synchronized (this) {
            if (this.D && this.E) {
                if (this.v) {
                    return this.B;
                }
                this.v = true;
                long max = Math.max(0L, (SystemClock.elapsedRealtimeNanos() - this.F) / 1000);
                this.B = max;
                AudioRecord audioRecord = this.p;
                if (audioRecord != null) {
                    try {
                        if (audioRecord.getRecordingState() == 3) {
                            audioRecord.stop();
                        }
                    } catch (IllegalStateException e) {
                        this.f.a("AudioRecord stop failed", e);
                    }
                }
                r3a r3aVar = this.f;
                r3aVar.b("recording stop boundary: presentationTimeUs=" + max);
                return max;
            }
            return Long.MAX_VALUE;
        }
    }

    public final void s() {
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = 0;
        this.A = false;
        this.B = Long.MAX_VALUE;
        this.F = 0L;
        this.H = 0L;
        this.G = 0L;
        this.J = 0;
        this.I = 0;
        this.C = 0L;
        this.K = 0;
        this.M = 0L;
        this.L = 0L;
        this.P = Long.MIN_VALUE;
        this.O = Long.MIN_VALUE;
        this.R = Long.MIN_VALUE;
        this.Q = Long.MIN_VALUE;
        this.S = Long.MIN_VALUE;
        this.T = 0L;
        this.U = 0;
        this.W = 0;
        this.V = 0;
        this.Y = 0;
        this.X = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = false;
        this.d0 = Long.MIN_VALUE;
        this.t = null;
        this.u = null;
        this.j.clear();
    }

    public final long t(int i) {
        long max = Math.max(0L, ((SystemClock.elapsedRealtimeNanos() - this.F) / 1000) - ((i * 1000000) / 48000));
        int i2 = Build.VERSION.SDK_INT;
        r3a r3aVar = this.f;
        if (i2 >= 24) {
            AudioRecord audioRecord = this.p;
            AudioTimestamp audioTimestamp = this.k;
            if (audioRecord.getTimestamp(audioTimestamp, 1) == 0) {
                long max2 = Math.max(0L, ((audioTimestamp.nanoTime - this.F) / 1000) - ((audioTimestamp.framePosition * 1000000) / 48000));
                r3aVar.b("audio timestamp alignment: framePosition=" + audioTimestamp.framePosition + ", timestampDeltaUs=" + ((audioTimestamp.nanoTime - this.F) / 1000) + ", timestampBaseUs=" + max2 + ", readCompletionBaseUs=" + max);
                return max2;
            }
        }
        r3aVar.b("audio timestamp unavailable: readCompletionBaseUs=" + max);
        return max;
    }

    public final void u(MediaFormat mediaFormat, boolean z) {
        String str;
        if (z) {
            try {
                this.N = f(mediaFormat);
                k4a k4aVar = this.a;
                byte b = this.e;
                synchronized (k4aVar) {
                    try {
                        k4aVar.u = b;
                    } finally {
                    }
                }
            } catch (h4a e) {
                if (!this.x) {
                    this.x = true;
                    this.f.a("recording segment rejected; earlier segments are kept", e);
                    this.h.a(e);
                    return;
                }
                return;
            } catch (IOException e2) {
                ffa.o(e2);
                return;
            }
        }
        r3a r3aVar = this.f;
        StringBuilder sb = new StringBuilder();
        if (z) {
            str = "video";
        } else {
            str = "audio";
        }
        sb.append(str);
        sb.append(" output format: ");
        sb.append(mediaFormat);
        r3aVar.b(sb.toString());
        this.a.n(mediaFormat, z);
    }

    public final synchronized void v(h3a h3aVar, h3a h3aVar2) {
        if (this.E) {
            return;
        }
        if (this.D) {
            try {
                this.o.start();
                this.p.startRecording();
                if (this.p.getRecordingState() == 3) {
                    this.F = SystemClock.elapsedRealtimeNanos();
                    this.t = h3aVar;
                    this.u = h3aVar2;
                    this.E = true;
                    r3a r3aVar = this.f;
                    r3aVar.b("audio and video recording started: timeOriginNs=" + this.F + ", timelineOffsetUs=" + this.b + ", audioSessionId=" + this.p.getAudioSessionId());
                    this.r = new Thread(new g3a(this, (byte) 1), "RoundVideoVideoEncoder");
                    this.s = new Thread(new g3a(this, (byte) 2), "RoundVideoAudioEncoder");
                    this.z = 2;
                    this.r.start();
                    this.s.start();
                    return;
                }
                throw new IllegalStateException("Unable to start AudioRecord");
            } catch (RuntimeException e) {
                p();
                throw e;
            }
        }
        throw new IllegalStateException("Recorder is not prepared");
    }

    public final void w() {
        long j;
        long j2;
        long j3;
        long j4;
        String valueOf;
        String valueOf2;
        String valueOf3;
        String valueOf4;
        Long valueOf5;
        String valueOf6;
        r();
        synchronized (this) {
            if (this.D && !this.y) {
                if (!this.E) {
                    p();
                    return;
                }
                this.y = true;
                try {
                    this.n.signalEndOfInputStream();
                } catch (IllegalStateException e) {
                    this.f.a("video encoder EOS failed", e);
                }
                h(this.r, 5000L);
                h(this.s, 5000L);
                Object obj = "n/a";
                if (g()) {
                    j = this.Q - this.O;
                } else {
                    j = Long.MIN_VALUE;
                }
                if (g()) {
                    j2 = this.R - this.P;
                } else {
                    j2 = Long.MIN_VALUE;
                }
                long j5 = this.O;
                long j6 = this.P;
                if (j5 != Long.MIN_VALUE && j6 > j5) {
                    j3 = j6 - j5;
                } else {
                    j3 = 0;
                }
                long j7 = this.Q;
                long j8 = this.R;
                if (j7 != Long.MIN_VALUE && j8 > j7) {
                    j4 = j8 - j7;
                } else {
                    j4 = 0;
                }
                r3a r3aVar = this.f;
                StringBuilder sb = new StringBuilder("codec summary: videoBuffers=");
                sb.append(this.I);
                sb.append(", videoBytes=");
                sb.append(this.G);
                sb.append(", videoPts=");
                long j9 = j3;
                sb.append(m(this.O, this.P));
                sb.append(", actualVideoBitrate=");
                long j10 = this.G;
                if (j9 <= 0) {
                    valueOf = "n/a";
                } else {
                    valueOf = String.valueOf((j10 * 8000000) / j9);
                }
                sb.append(valueOf);
                sb.append(", keyframes=");
                sb.append(this.U);
                sb.append(", maxKeyframeIntervalUs=");
                sb.append(this.T);
                sb.append(", nonMonotonicVideoPts=");
                sb.append(this.V);
                sb.append(", audioBuffers=");
                sb.append(this.J);
                sb.append(", audioBytes=");
                sb.append(this.H);
                sb.append(", audioPts=");
                sb.append(m(this.Q, this.R));
                sb.append(", actualAudioBitrate=");
                long j11 = this.H;
                if (j4 <= 0) {
                    valueOf2 = "n/a";
                } else {
                    valueOf2 = String.valueOf((j11 * 8000000) / j4);
                }
                sb.append(valueOf2);
                sb.append(", nonMonotonicAudioPts=");
                sb.append(this.W);
                sb.append(", avStartDeltaUs=");
                if (j == Long.MIN_VALUE) {
                    valueOf3 = "n/a";
                } else {
                    valueOf3 = String.valueOf(j);
                }
                sb.append(valueOf3);
                sb.append(", avEndDeltaUs=");
                if (j2 == Long.MIN_VALUE) {
                    valueOf4 = "n/a";
                } else {
                    valueOf4 = String.valueOf(j2);
                }
                sb.append(valueOf4);
                sb.append(", audioReadErrors=");
                sb.append(this.X);
                sb.append(", emptyAudioReads=");
                sb.append(this.Y);
                sb.append(", droppedAudioBuffers=");
                sb.append(this.Z);
                sb.append(", droppedAudioAfterStop=");
                sb.append(this.a0);
                sb.append(", droppedVideoAfterStop=");
                sb.append(this.b0);
                sb.append(", stopPresentationTimeUs=");
                if (this.B == Long.MAX_VALUE) {
                    valueOf5 = "n/a";
                } else {
                    valueOf5 = Long.valueOf(this.B);
                }
                sb.append(valueOf5);
                sb.append(", alignedAudioStartDeltaUs=");
                long j12 = this.d0;
                if (j12 == Long.MIN_VALUE) {
                    valueOf6 = "n/a";
                } else {
                    valueOf6 = String.valueOf(j12);
                }
                sb.append(valueOf6);
                sb.append(", codecLatencyAvgMs=");
                int i = this.K;
                if (i != 0) {
                    obj = Float.valueOf((((float) this.L) / i) / 1000000.0f);
                }
                sb.append(obj);
                sb.append(", codecLatencyMaxMs=");
                sb.append(((float) this.M) / 1000000.0f);
                r3aVar.b(sb.toString());
                synchronized (this) {
                    if (this.z > 0) {
                        this.w = true;
                    }
                }
                if (this.w) {
                    h(this.r, 1000L);
                    h(this.s, 1000L);
                }
                synchronized (this) {
                    if (this.z > 0) {
                        this.A = true;
                        this.f.b("codec release deferred until encoder threads exit: running=" + this.z);
                        return;
                    }
                    p();
                }
            }
        }
    }

    public final void x(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i;
        if (byteBuffer != null && !this.x) {
            if (z) {
                try {
                    int i2 = this.N;
                    if (i2 > 0 && (bufferInfo.flags & 1) != 0 && (i = bufferInfo.size) > i2) {
                        bufferInfo.offset += i2;
                        bufferInfo.size = i - i2;
                    }
                } catch (IOException e) {
                    ffa.o(e);
                    return;
                }
            }
            this.a.q(z, byteBuffer, bufferInfo, this.b);
        }
    }
}
