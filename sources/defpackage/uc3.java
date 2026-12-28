package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
public final class uc3 {
    public final MediaCodec.BufferInfo a;
    public final MediaFormat b;
    public final dt4 c;
    public final MediaCodec d;
    public final Surface e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final AtomicBoolean i;
    public dt4 j;
    public ByteBuffer k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;

    public uc3(Context context, dt4 dt4Var, MediaFormat mediaFormat, String str, boolean z, Surface surface) {
        Object[] objArr;
        MediaCodec mediaCodec;
        int i;
        this.c = dt4Var;
        this.b = mediaFormat;
        this.g = z;
        String str2 = dt4Var.t;
        str2.getClass();
        boolean m = sm7.m(str2);
        this.h = m;
        this.a = new MediaCodec.BufferInfo();
        this.l = -1;
        this.m = -1;
        this.i = new AtomicBoolean();
        mb3.a(z, m);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 31 && pe.j(mediaFormat, "color-transfer-request", 0) == 3) {
            objArr = 1;
        } else {
            objArr = null;
        }
        Surface surface2 = null;
        try {
            mediaCodec = MediaCodec.createByCodecName(str);
        } catch (Exception e) {
            e = e;
            mediaCodec = null;
        }
        try {
            Trace.beginSection("configureCodec");
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, !z ? 1 : 0);
            Trace.endSection();
            if (objArr != null) {
                MediaFormat inputFormat = mediaCodec.getInputFormat();
                if (i2 >= 31 && pe.j(inputFormat, "color-transfer-request", 0) == 3) {
                    z2 = true;
                }
                evh.e("Tone-mapping requested but not supported by the decoder.", z2);
            }
            if (m && !z) {
                surface2 = mediaCodec.createInputSurface();
            }
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            this.d = mediaCodec;
            this.e = surface2;
            this.f = t7f.Q(context) ? 1 : 5;
        } catch (Exception e2) {
            e = e2;
            cdg.c("DefaultCodec", "MediaCodec error", e);
            if (surface2 != null) {
                surface2.release();
            }
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            if (!(e instanceof IOException) && !(e instanceof MediaCodec.CodecException)) {
                if (e instanceof IllegalArgumentException) {
                    if (z) {
                        i = 3003;
                    } else {
                        i = 4003;
                    }
                } else {
                    i = 1001;
                }
            } else if (z) {
                i = 3001;
            } else {
                i = 4001;
            }
            throw bb4.c(e, i, new h64(mediaFormat.toString(), str, this.h, z));
        }
    }

    public static defpackage.dt4 a(android.media.MediaFormat r25, boolean r26, defpackage.jm7 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc3.a(android.media.MediaFormat, boolean, jm7):dt4");
    }

    public final bb4 b(RuntimeException runtimeException) {
        int i;
        boolean z = this.g;
        if (z) {
            i = 3002;
        } else {
            i = 4002;
        }
        return bb4.c(runtimeException, i, new h64(this.b.toString(), c(), this.h, z));
    }

    public final String c() {
        int i = Build.VERSION.SDK_INT;
        MediaCodec mediaCodec = this.d;
        if (i >= 29) {
            return pe.f(mediaCodec);
        }
        return mediaCodec.getName();
    }

    public final ByteBuffer d() {
        if (!g(true)) {
            return null;
        }
        long j = this.a.presentationTimeUs;
        mb3.a(this.g, this.h);
        return this.k;
    }

    public final boolean e() {
        if (this.o && this.m == -1) {
            return true;
        }
        return false;
    }

    public final boolean f(wb3 wb3Var) {
        MediaCodec mediaCodec = this.d;
        if (!this.n) {
            if (this.l < 0) {
                try {
                    int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                    this.l = dequeueInputBuffer;
                    if (dequeueInputBuffer < 0) {
                        return false;
                    }
                    try {
                        wb3Var.c = mediaCodec.getInputBuffer(dequeueInputBuffer);
                        wb3Var.clear();
                    } catch (RuntimeException e) {
                        cdg.c("DefaultCodec", "MediaCodec error", e);
                        throw b(e);
                    }
                } catch (RuntimeException e2) {
                    cdg.c("DefaultCodec", "MediaCodec error", e2);
                    throw b(e2);
                }
            }
            wb3Var.c.getClass();
            return true;
        }
        return false;
    }

    public final boolean g(boolean z) {
        MediaCodec mediaCodec = this.d;
        MediaCodec.BufferInfo bufferInfo = this.a;
        if (this.m < 0) {
            if (!this.o) {
                try {
                    int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    this.m = dequeueOutputBuffer;
                    boolean z2 = this.h;
                    boolean z3 = this.g;
                    if (dequeueOutputBuffer < 0) {
                        if (dequeueOutputBuffer == -2) {
                            MediaFormat outputFormat = mediaCodec.getOutputFormat();
                            dt4 dt4Var = this.c;
                            this.j = a(outputFormat, z3, dt4Var.m);
                            if (z3) {
                                if (Objects.equals(dt4Var.t, "audio/raw")) {
                                    ct4 a = this.j.a();
                                    a.M = dt4Var.N;
                                    a.P = dt4Var.Q;
                                    this.j = new dt4(a);
                                }
                            } else if (z2) {
                                this.i.set(true);
                            } else if (Objects.equals(c(), "c2.android.aac.encoder")) {
                                ct4 a2 = this.j.a();
                                a2.Q = 1600;
                                this.j = new dt4(a2);
                            }
                            long j = bufferInfo.presentationTimeUs;
                            mb3.a(z3, z2);
                        }
                    } else {
                        int i = bufferInfo.flags;
                        if ((i & 4) != 0) {
                            this.o = true;
                            mb3.a(z3, z2);
                            if (bufferInfo.size == 0) {
                                j();
                                return false;
                            }
                            i = bufferInfo.flags & (-5);
                            bufferInfo.flags = i;
                        }
                        if ((i & 2) != 0) {
                            j();
                            return false;
                        } else if (z) {
                            try {
                                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(this.m);
                                outputBuffer.getClass();
                                this.k = outputBuffer;
                                outputBuffer.position(bufferInfo.offset);
                                this.k.limit(bufferInfo.offset + bufferInfo.size);
                                return true;
                            } catch (RuntimeException e) {
                                cdg.c("DefaultCodec", "MediaCodec error", e);
                                throw b(e);
                            }
                        }
                    }
                } catch (RuntimeException e2) {
                    cdg.c("DefaultCodec", "MediaCodec error", e2);
                    throw b(e2);
                }
            }
            return false;
        }
        return true;
    }

    public final void h(wb3 wb3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        boolean z = true;
        evh.p("Input buffer can not be queued after the input stream has ended.", !this.n);
        ByteBuffer byteBuffer = wb3Var.c;
        if (byteBuffer != null && byteBuffer.hasRemaining()) {
            i = wb3Var.c.position();
            i2 = wb3Var.c.remaining();
        } else {
            i = 0;
            i2 = 0;
        }
        long j2 = wb3Var.e;
        boolean isEndOfStream = wb3Var.isEndOfStream();
        boolean z2 = this.h;
        boolean z3 = this.g;
        if (isEndOfStream) {
            this.n = true;
            mb3.a(z3, z2);
            if (z3) {
                ByteBuffer byteBuffer2 = wb3Var.c;
                if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                    z = false;
                }
                evh.q(z);
                j2 = 0;
                i3 = 0;
                i5 = 0;
            } else {
                i3 = i;
                i5 = i2;
            }
            j = j2;
            i4 = 4;
        } else {
            i3 = i;
            i4 = 0;
            i5 = i2;
            j = j2;
        }
        try {
            this.d.queueInputBuffer(this.l, i3, i5, j, i4);
            mb3.a(z3, z2);
            this.l = -1;
            wb3Var.c = null;
        } catch (RuntimeException e) {
            cdg.c("DefaultCodec", "MediaCodec error", e);
            throw b(e);
        }
    }

    public final void i() {
        this.k = null;
        Surface surface = this.e;
        if (surface != null) {
            surface.release();
        }
        this.d.release();
    }

    public final void j() {
        MediaCodec.BufferInfo bufferInfo = this.a;
        bufferInfo.getClass();
        k(bufferInfo.presentationTimeUs, false);
    }

    public final void k(long j, boolean z) {
        this.k = null;
        try {
            MediaCodec mediaCodec = this.d;
            int i = this.m;
            if (z) {
                mediaCodec.releaseOutputBuffer(i, j * 1000);
                mb3.a(this.g, this.h);
            } else {
                mediaCodec.releaseOutputBuffer(i, false);
            }
            this.m = -1;
        } catch (RuntimeException e) {
            cdg.c("DefaultCodec", "MediaCodec error", e);
            throw b(e);
        }
    }
}
