package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MP4Builder;
import org.telegram.messenger.video.Mp4Movie;
public final class cy9 {
    public final File a;
    public final short b;
    public final boolean c;
    public final boolean d;
    public final lx9 e;
    public final hv9 f;
    public volatile n40 g;
    public MP4Builder k;
    public MediaFormat l;
    public MediaFormat m;
    public long p;
    public long q;
    public long r;
    public long t;
    public byte u;
    public ByteBuffer v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final ArrayList h = new ArrayList();
    public final by9 i = new by9(33333);
    public final by9 j = new by9(21333);
    public int n = -1;
    public int o = -1;
    public long s = Long.MIN_VALUE;
    public final MediaCodec.BufferInfo w = new MediaCodec.BufferInfo();

    public cy9(File file, int i, boolean z, boolean z2, lx9 lx9Var, hv9 hv9Var) {
        this.a = file;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = lx9Var;
        this.f = hv9Var;
    }

    public static int a(ByteBuffer byteBuffer) {
        if (byteBuffer.limit() >= 4 && byteBuffer.get(0) == 0 && byteBuffer.get(1) == 0 && byteBuffer.get(2) == 0 && byteBuffer.get(3) == 1) {
            return 4;
        }
        if (byteBuffer.limit() >= 3 && byteBuffer.get(0) == 0 && byteBuffer.get(1) == 0 && byteBuffer.get(2) == 1) {
            return 3;
        }
        return 0;
    }

    public static String d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        return "offset=" + bufferInfo.offset + ", size=" + bufferInfo.size + ", ptsUs=" + bufferInfo.presentationTimeUs + ", flags=" + bufferInfo.flags + ", position=" + byteBuffer.position() + ", limit=" + byteBuffer.limit() + ", capacity=" + byteBuffer.capacity();
    }

    public static String e(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i;
        int i2;
        String str;
        q(byteBuffer, bufferInfo);
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size + i3;
        int f = f(byteBuffer, i3, i4);
        if (f == bufferInfo.offset) {
            i = p(byteBuffer, f, i4);
            i2 = 0;
            while (f >= 0) {
                i2++;
                f = f(byteBuffer, p(byteBuffer, f, i4) + f, i4);
            }
        } else {
            i = 0;
            i2 = 0;
        }
        StringBuilder sb = new StringBuilder(d(byteBuffer, bufferInfo));
        sb.append(", format=");
        if (i2 > 0) {
            str = "annex-b";
        } else {
            str = "avcc";
        }
        sb.append(str);
        sb.append(", nalCount=");
        sb.append(i2);
        sb.append(", firstPrefix=");
        sb.append(i);
        sb.append(", head=");
        int i5 = bufferInfo.offset;
        StringBuilder sb2 = new StringBuilder();
        int min = Math.min(16, i4 - i5);
        for (int i6 = 0; i6 < min; i6++) {
            if (i6 > 0) {
                sb2.append(' ');
            }
            int i7 = byteBuffer.get(i5 + i6) & 255;
            if (i7 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i7));
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public static int f(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        while (true) {
            int i4 = i + 2;
            if (i4 < i2) {
                if (byteBuffer.get(i) != 0 || byteBuffer.get(i + 1) != 0 || (byteBuffer.get(i4) != 1 && ((i3 = i + 3) >= i2 || byteBuffer.get(i4) != 0 || byteBuffer.get(i3) != 1))) {
                    i++;
                }
            } else {
                return -1;
            }
        }
        return i;
    }

    public static boolean n(MediaFormat mediaFormat, MediaFormat mediaFormat2, String... strArr) {
        if (mediaFormat != null) {
            for (String str : strArr) {
                ByteBuffer byteBuffer = mediaFormat.getByteBuffer(str);
                ByteBuffer byteBuffer2 = mediaFormat2.getByteBuffer(str);
                if (byteBuffer != null && byteBuffer2 != null) {
                    int a = a(byteBuffer);
                    int a2 = a(byteBuffer2);
                    int limit = byteBuffer.limit() - a;
                    if (limit == byteBuffer2.limit() - a2) {
                        for (int i = 0; i < limit; i++) {
                            if (byteBuffer.get(a + i) == byteBuffer2.get(a2 + i)) {
                            }
                        }
                        continue;
                    }
                } else if (byteBuffer == byteBuffer2) {
                }
            }
            return true;
        }
        return false;
    }

    public static int p(ByteBuffer byteBuffer, int i, int i2) {
        if (i + 3 < i2 && byteBuffer.get(i + 2) == 0) {
            return 4;
        }
        return 3;
    }

    public static void q(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i = bufferInfo.offset;
        int i2 = bufferInfo.size;
        long j = i + i2;
        if (i >= 0 && i2 >= 0 && j <= byteBuffer.limit()) {
            return;
        }
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int capacity = byteBuffer.capacity();
        throw new IOException("Invalid codec buffer range: offset=" + i3 + ", size=" + i4 + ", position=" + position + ", limit=" + limit + ", capacity=" + capacity);
    }

    public final MediaCodec.BufferInfo b(boolean z, MediaCodec.BufferInfo bufferInfo, long j) {
        by9 by9Var;
        long max;
        by9 by9Var2 = this.j;
        by9 by9Var3 = this.i;
        if (z) {
            by9Var = by9Var3;
        } else {
            by9Var = by9Var2;
        }
        if (j < 0) {
            max = Math.max(0L, j + bufferInfo.presentationTimeUs);
        } else {
            if (this.s != j) {
                this.s = j;
                this.t = Math.max(j, Math.max(by9Var3.a(), by9Var2.a()));
                by9Var3.a = Long.MIN_VALUE;
                by9Var3.b = Long.MIN_VALUE;
                by9Var2.a = Long.MIN_VALUE;
                by9Var2.b = Long.MIN_VALUE;
            }
            long j2 = by9Var.a;
            if (j2 == Long.MIN_VALUE) {
                j2 = bufferInfo.presentationTimeUs;
                by9Var.a = j2;
            }
            max = Math.max(0L, bufferInfo.presentationTimeUs - j2) + this.t;
        }
        long j3 = bufferInfo.presentationTimeUs;
        long j4 = by9Var.b;
        if (j4 != Long.MIN_VALUE) {
            long j5 = j3 - j4;
            if (j5 > 0 && j5 < 1000000) {
                by9Var.d = j5;
            }
        }
        by9Var.b = j3;
        by9Var.c = Math.max(by9Var.c, max);
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, max, bufferInfo.flags);
        return bufferInfo2;
    }

    public final synchronized void c(File file) {
        if (this.k != null) {
            long nanoTime = System.nanoTime();
            try {
                this.k.finishMovie(file);
                lx9 lx9Var = this.e;
                lx9Var.b("MP4 preview written: file=" + file.getName() + ", size=" + file.length() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
            } catch (Exception e) {
                throw new IOException("Unable to create preview MP4", e);
            }
        } else {
            throw new IOException("MP4 tracks are not initialized");
        }
    }

    public final synchronized void g() {
        if (this.z) {
            return;
        }
        if (this.k != null) {
            long nanoTime = System.nanoTime();
            try {
                this.k.finishMovie();
                this.z = true;
                m(this.a.length());
                lx9 lx9Var = this.e;
                lx9Var.b("MP4 finalized: file=" + this.a.getName() + ", size=" + this.a.length() + ", videoSamples=" + this.q + ", audioSamples=" + this.r + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                return;
            } catch (Exception e) {
                throw new IOException("Unable to finish MP4", e);
            }
        }
        throw new IOException("MP4 tracks are not initialized");
    }

    public final synchronized long h() {
        long a;
        a = this.i.a();
        if (this.c) {
            a = Math.max(a, this.j.a());
        }
        return a / 1000;
    }

    public final synchronized int i() {
        MediaFormat mediaFormat = this.l;
        if (mediaFormat != null && mediaFormat.containsKey("height")) {
            return this.l.getInteger("height");
        }
        return this.b;
    }

    public final synchronized int j() {
        MediaFormat mediaFormat = this.l;
        if (mediaFormat != null && mediaFormat.containsKey("width")) {
            return this.l.getInteger("width");
        }
        return this.b;
    }

    public final void k() {
        boolean z = this.d;
        ArrayList arrayList = this.h;
        if (this.l != null) {
            boolean z2 = this.c;
            if (!z2 || this.m != null) {
                Mp4Movie mp4Movie = new Mp4Movie();
                File file = this.a;
                mp4Movie.setCacheFile(file);
                int j = j();
                int i = i();
                mp4Movie.setSize(j, i);
                try {
                    MP4Builder createMovie = new MP4Builder().createMovie(mp4Movie, z, false);
                    this.k = createMovie;
                    this.n = createMovie.addTrack(this.l, false);
                    if (z2) {
                        this.o = this.k.addTrack(this.m, true);
                    }
                    lx9 lx9Var = this.e;
                    lx9Var.b("MP4 initialized: file=" + file.getName() + ", output=" + j + "x" + i + ", includeAudio=" + z2 + ", splitMdat=" + z + ", pendingSamples=" + arrayList.size());
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ay9 ay9Var = (ay9) arrayList.get(i2);
                        s(ay9Var.a, ay9Var.b, ay9Var.c);
                    }
                    arrayList.clear();
                } catch (Exception e) {
                    throw new IOException("Unable to initialize MP4", e);
                }
            }
        }
    }

    public final void l(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int position;
        int limit;
        int i;
        int i2;
        q(byteBuffer, bufferInfo);
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size + i3;
        int f = f(byteBuffer, i3, i4);
        int i5 = bufferInfo.offset;
        MediaCodec.BufferInfo bufferInfo2 = this.w;
        if (f != i5) {
            int i6 = bufferInfo.size;
            ByteBuffer byteBuffer2 = this.v;
            if (byteBuffer2 == null || byteBuffer2.capacity() < i6) {
                this.v = ByteBuffer.allocateDirect(i6);
            }
            this.v.clear();
            position = byteBuffer.position();
            limit = byteBuffer.limit();
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.v.put(byteBuffer);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                this.v.flip();
                bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                return;
            } finally {
            }
        }
        int i7 = 0;
        int i8 = f;
        int i9 = 0;
        while (i8 >= 0) {
            int p = p(byteBuffer, i8, i4) + i8;
            i8 = f(byteBuffer, p, i4);
            if (i8 < 0) {
                i2 = i4;
            } else {
                i2 = i8;
            }
            if (i2 > p) {
                i7++;
                i9 = ((i2 + 4) - p) + i9;
            }
        }
        if (i7 != 0) {
            ByteBuffer byteBuffer3 = this.v;
            if (byteBuffer3 == null || byteBuffer3.capacity() < i9) {
                this.v = ByteBuffer.allocateDirect(i9);
            }
            this.v.clear();
            position = byteBuffer.position();
            limit = byteBuffer.limit();
            while (f >= 0) {
                try {
                    int p2 = f + p(byteBuffer, f, i4);
                    int f2 = f(byteBuffer, p2, i4);
                    if (f2 < 0) {
                        i = i4;
                    } else {
                        i = f2;
                    }
                    if (i > p2) {
                        this.v.putInt(i - p2);
                        byteBuffer.position(p2);
                        byteBuffer.limit(i);
                        this.v.put(byteBuffer);
                        byteBuffer.limit(limit);
                    }
                    f = f2;
                } finally {
                }
            }
            byteBuffer.limit(limit);
            byteBuffer.position(position);
            this.v.flip();
            bufferInfo2.set(0, this.v.remaining(), bufferInfo.presentationTimeUs, bufferInfo.flags);
            return;
        }
        ej6.n("Annex-B video sample contains no NAL units");
    }

    public final void m(long j) {
        if (j > this.p) {
            this.p = j;
            if (this.y) {
                return;
            }
            hv9 hv9Var = this.f;
            iz9 iz9Var = (iz9) hv9Var.b;
            fz9 fz9Var = (fz9) hv9Var.c;
            synchronized (iz9Var.g) {
                long j2 = fz9Var.c;
                long j3 = j - j2;
                if (j3 > 0 && !fz9Var.d) {
                    fz9Var.c = j;
                    iz9Var.k.execute(new p50(iz9Var, fz9Var, j2, j3, (byte) 14));
                }
            }
        }
    }

    public final synchronized void o(android.media.MediaFormat r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy9.o(android.media.MediaFormat, boolean):void");
    }

    public final synchronized void r(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j) {
        if (!this.z && ((z || this.c) && bufferInfo.size > 0)) {
            MediaCodec.BufferInfo b = b(z, bufferInfo, j);
            n40 n40Var = this.g;
            if (z && n40Var != null) {
                n40Var.e(bufferInfo.presentationTimeUs, b.presentationTimeUs);
            }
            if (this.k == null) {
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                allocateDirect.put(byteBuffer).flip();
                b.offset = 0;
                this.h.add(new ay9(z, allocateDirect, b));
                return;
            }
            s(z, byteBuffer, b);
        }
    }

    public final void s(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer byteBuffer2;
        MediaCodec.BufferInfo bufferInfo2;
        String str;
        String d;
        int i;
        lx9 lx9Var = this.e;
        String str2 = null;
        if (z) {
            try {
                if (!this.x) {
                    str2 = e(byteBuffer, bufferInfo);
                }
                l(byteBuffer, bufferInfo);
                byteBuffer2 = this.v;
                bufferInfo2 = this.w;
                if (!this.x) {
                    this.x = true;
                    lx9Var.b("first video sample prepared: " + str2 + ", outputSize=" + bufferInfo2.size);
                }
            } catch (Exception e) {
                if (z) {
                    if (str2 == null) {
                        try {
                            d = e(byteBuffer, bufferInfo);
                        } catch (Exception unused) {
                            d = d(byteBuffer, bufferInfo);
                        }
                        str2 = d;
                    }
                } else {
                    str2 = d(byteBuffer, bufferInfo);
                }
                StringBuilder sb = new StringBuilder("MP4 sample write failed: track=");
                String str3 = "audio";
                if (!z) {
                    str = "audio";
                } else {
                    str = "video";
                }
                lx9Var.a(zt6.q(str, ", ", str2, sb), e);
                StringBuilder sb2 = new StringBuilder("Unable to write ");
                if (z) {
                    str3 = "video";
                }
                throw new IOException(zt6.q(str3, " MP4 sample: ", str2, sb2), e);
            }
        } else {
            byteBuffer2 = byteBuffer;
            bufferInfo2 = bufferInfo;
        }
        MP4Builder mP4Builder = this.k;
        if (z) {
            i = this.n;
        } else {
            i = this.o;
        }
        long writeSampleData = mP4Builder.writeSampleData(i, byteBuffer2, bufferInfo2, false);
        if (z) {
            this.q++;
        } else {
            this.r++;
        }
        if (writeSampleData > 0) {
            m(writeSampleData);
        }
    }
}
