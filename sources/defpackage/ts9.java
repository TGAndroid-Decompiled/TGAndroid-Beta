package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MP4Builder;
import org.telegram.messenger.video.Mp4Movie;
public final class ts9 {
    public final File a;
    public final short b;
    public final boolean c;
    public final boolean d;
    public final js9 e;
    public final sc8 f;
    public MP4Builder j;
    public MediaFormat k;
    public MediaFormat l;
    public long o;
    public long p;
    public long q;
    public long s;
    public int t;
    public ByteBuffer u;
    public boolean w;
    public boolean x;
    public boolean y;
    public final ArrayList g = new ArrayList();
    public final ss9 h = new ss9(33333);
    public final ss9 i = new ss9(21333);
    public int m = -1;
    public int n = -1;
    public long r = Long.MIN_VALUE;
    public final MediaCodec.BufferInfo v = new MediaCodec.BufferInfo();

    public ts9(File file, int i, boolean z, boolean z2, js9 js9Var, sc8 sc8Var) {
        this.a = file;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = js9Var;
        this.f = sc8Var;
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
        p(byteBuffer, bufferInfo);
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size + i3;
        int f = f(byteBuffer, i3, i4);
        if (f == bufferInfo.offset) {
            i = o(byteBuffer, f, i4);
            i2 = 0;
            while (f >= 0) {
                i2++;
                f = f(byteBuffer, o(byteBuffer, f, i4) + f, i4);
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

    public static boolean m(MediaFormat mediaFormat, MediaFormat mediaFormat2, String... strArr) {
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

    public static int o(ByteBuffer byteBuffer, int i, int i2) {
        if (i + 3 < i2 && byteBuffer.get(i + 2) == 0) {
            return 4;
        }
        return 3;
    }

    public static void p(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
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
        ss9 ss9Var;
        long max;
        ss9 ss9Var2 = this.i;
        ss9 ss9Var3 = this.h;
        if (z) {
            ss9Var = ss9Var3;
        } else {
            ss9Var = ss9Var2;
        }
        if (j < 0) {
            max = Math.max(0L, j + bufferInfo.presentationTimeUs);
        } else {
            if (this.r != j) {
                this.r = j;
                this.s = Math.max(j, Math.max(ss9Var3.a(), ss9Var2.a()));
                ss9Var3.a = Long.MIN_VALUE;
                ss9Var3.b = Long.MIN_VALUE;
                ss9Var2.a = Long.MIN_VALUE;
                ss9Var2.b = Long.MIN_VALUE;
            }
            long j2 = ss9Var.a;
            if (j2 == Long.MIN_VALUE) {
                j2 = bufferInfo.presentationTimeUs;
                ss9Var.a = j2;
            }
            max = Math.max(0L, bufferInfo.presentationTimeUs - j2) + this.s;
        }
        long j3 = bufferInfo.presentationTimeUs;
        long j4 = ss9Var.b;
        if (j4 != Long.MIN_VALUE) {
            long j5 = j3 - j4;
            if (j5 > 0 && j5 < 1000000) {
                ss9Var.d = j5;
            }
        }
        ss9Var.b = j3;
        ss9Var.c = Math.max(ss9Var.c, max);
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(bufferInfo.offset, bufferInfo.size, max, bufferInfo.flags);
        return bufferInfo2;
    }

    public final synchronized void c(File file) {
        if (this.j != null) {
            long nanoTime = System.nanoTime();
            try {
                this.j.finishMovie(file);
                js9 js9Var = this.e;
                js9Var.b("MP4 preview written: file=" + file.getName() + ", size=" + file.length() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
            } catch (Exception e) {
                throw new IOException("Unable to create preview MP4", e);
            }
        } else {
            throw new IOException("MP4 tracks are not initialized");
        }
    }

    public final synchronized void g() {
        if (this.y) {
            return;
        }
        if (this.j != null) {
            long nanoTime = System.nanoTime();
            try {
                this.j.finishMovie();
                this.y = true;
                l(this.a.length());
                js9 js9Var = this.e;
                js9Var.b("MP4 finalized: file=" + this.a.getName() + ", size=" + this.a.length() + ", videoSamples=" + this.p + ", audioSamples=" + this.q + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                return;
            } catch (Exception e) {
                throw new IOException("Unable to finish MP4", e);
            }
        }
        throw new IOException("MP4 tracks are not initialized");
    }

    public final synchronized long h() {
        long a;
        a = this.h.a();
        if (this.c) {
            a = Math.max(a, this.i.a());
        }
        return a / 1000;
    }

    public final synchronized int i() {
        return this.t;
    }

    public final void j() {
        boolean z = this.d;
        ArrayList arrayList = this.g;
        if (this.k != null) {
            boolean z2 = this.c;
            if (!z2 || this.l != null) {
                Mp4Movie mp4Movie = new Mp4Movie();
                File file = this.a;
                mp4Movie.setCacheFile(file);
                short s = this.b;
                mp4Movie.setSize(s, s);
                try {
                    MP4Builder createMovie = new MP4Builder().createMovie(mp4Movie, z, false);
                    this.j = createMovie;
                    this.m = createMovie.addTrack(this.k, false);
                    if (z2) {
                        this.n = this.j.addTrack(this.l, true);
                    }
                    js9 js9Var = this.e;
                    js9Var.b("MP4 initialized: file=" + file.getName() + ", output=" + ((int) s) + "x" + ((int) s) + ", includeAudio=" + z2 + ", splitMdat=" + z + ", pendingSamples=" + arrayList.size());
                    for (int i = 0; i < arrayList.size(); i++) {
                        rs9 rs9Var = (rs9) arrayList.get(i);
                        r(rs9Var.a, rs9Var.b, rs9Var.c);
                    }
                    arrayList.clear();
                } catch (Exception e) {
                    throw new IOException("Unable to initialize MP4", e);
                }
            }
        }
    }

    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int position;
        int limit;
        int i;
        int i2;
        p(byteBuffer, bufferInfo);
        int i3 = bufferInfo.offset;
        int i4 = bufferInfo.size + i3;
        int f = f(byteBuffer, i3, i4);
        int i5 = bufferInfo.offset;
        MediaCodec.BufferInfo bufferInfo2 = this.v;
        if (f != i5) {
            int i6 = bufferInfo.size;
            ByteBuffer byteBuffer2 = this.u;
            if (byteBuffer2 == null || byteBuffer2.capacity() < i6) {
                this.u = ByteBuffer.allocateDirect(i6);
            }
            this.u.clear();
            position = byteBuffer.position();
            limit = byteBuffer.limit();
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.u.put(byteBuffer);
                byteBuffer.limit(limit);
                byteBuffer.position(position);
                this.u.flip();
                bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                return;
            } finally {
            }
        }
        int i7 = 0;
        int i8 = f;
        int i9 = 0;
        while (i8 >= 0) {
            int o = o(byteBuffer, i8, i4) + i8;
            i8 = f(byteBuffer, o, i4);
            if (i8 < 0) {
                i2 = i4;
            } else {
                i2 = i8;
            }
            if (i2 > o) {
                i7++;
                i9 = ((i2 + 4) - o) + i9;
            }
        }
        if (i7 != 0) {
            ByteBuffer byteBuffer3 = this.u;
            if (byteBuffer3 == null || byteBuffer3.capacity() < i9) {
                this.u = ByteBuffer.allocateDirect(i9);
            }
            this.u.clear();
            position = byteBuffer.position();
            limit = byteBuffer.limit();
            while (f >= 0) {
                try {
                    int o2 = f + o(byteBuffer, f, i4);
                    int f2 = f(byteBuffer, o2, i4);
                    if (f2 < 0) {
                        i = i4;
                    } else {
                        i = f2;
                    }
                    if (i > o2) {
                        this.u.putInt(i - o2);
                        byteBuffer.position(o2);
                        byteBuffer.limit(i);
                        this.u.put(byteBuffer);
                        byteBuffer.limit(limit);
                    }
                    f = f2;
                } finally {
                }
            }
            byteBuffer.limit(limit);
            byteBuffer.position(position);
            this.u.flip();
            bufferInfo2.set(0, this.u.remaining(), bufferInfo.presentationTimeUs, bufferInfo.flags);
            return;
        }
        dt3.d("Annex-B video sample contains no NAL units");
    }

    public final void l(long j) {
        if (j > this.o) {
            this.o = j;
            if (this.x) {
                return;
            }
            sc8 sc8Var = this.f;
            zt9 zt9Var = (zt9) sc8Var.b;
            vt9 vt9Var = (vt9) sc8Var.c;
            synchronized (zt9Var.g) {
                long j2 = vt9Var.c;
                long j3 = j - j2;
                if (j3 > 0 && !vt9Var.d) {
                    vt9Var.c = j;
                    zt9Var.k.execute(new x30(zt9Var, vt9Var, j2, j3, (byte) 13));
                }
            }
        }
    }

    public final synchronized void n(android.media.MediaFormat r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts9.n(android.media.MediaFormat, boolean):void");
    }

    public final synchronized void q(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j) {
        if (!this.y && ((z || this.c) && bufferInfo.size > 0)) {
            MediaCodec.BufferInfo b = b(z, bufferInfo, j);
            if (this.j == null) {
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                allocateDirect.put(byteBuffer).flip();
                b.offset = 0;
                this.g.add(new rs9(z, allocateDirect, b));
                return;
            }
            r(z, byteBuffer, b);
        }
    }

    public final void r(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer byteBuffer2;
        MediaCodec.BufferInfo bufferInfo2;
        String str;
        String d;
        int i;
        js9 js9Var = this.e;
        String str2 = null;
        if (z) {
            try {
                if (!this.w) {
                    str2 = e(byteBuffer, bufferInfo);
                }
                k(byteBuffer, bufferInfo);
                byteBuffer2 = this.u;
                bufferInfo2 = this.v;
                if (!this.w) {
                    this.w = true;
                    js9Var.b("first video sample prepared: " + str2 + ", outputSize=" + bufferInfo2.size);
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
                js9Var.a(rw6.p(str, ", ", str2, sb), e);
                StringBuilder sb2 = new StringBuilder("Unable to write ");
                if (z) {
                    str3 = "video";
                }
                throw new IOException(rw6.p(str3, " MP4 sample: ", str2, sb2), e);
            }
        } else {
            byteBuffer2 = byteBuffer;
            bufferInfo2 = bufferInfo;
        }
        MP4Builder mP4Builder = this.j;
        if (z) {
            i = this.m;
        } else {
            i = this.n;
        }
        long writeSampleData = mP4Builder.writeSampleData(i, byteBuffer2, bufferInfo2, false);
        if (z) {
            this.p++;
        } else {
            this.q++;
        }
        if (writeSampleData > 0) {
            l(writeSampleData);
        }
    }
}
