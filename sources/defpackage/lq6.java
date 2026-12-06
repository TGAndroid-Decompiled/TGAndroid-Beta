package defpackage;

import android.util.LongSparseArray;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
public final class lq6 implements ia4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public hq6 A;
    public kq6 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final dd3 a;
    public int[] a0;
    public final zkc b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final hmb h;
    public int h0;
    public final r48 i;
    public int i0;
    public final r48 j;
    public int j0;
    public final r48 k;
    public boolean k0;
    public final r48 l;
    public boolean l0;
    public final r48 m;
    public boolean m0;
    public final r48 n;
    public short n0;
    public final r48 o;
    public byte o0;
    public final r48 p;
    public boolean p0;
    public final r48 q;
    public ka4 q0;
    public final r48 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = dkc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        iq1.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        iq1.r(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public lq6(hmb hmbVar, int i) {
        boolean z;
        dd3 dd3Var = new dd3();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = dd3Var;
        dd3Var.d = new ad3(this, (byte) 21);
        this.h = hmbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new zkc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new r48(4);
        this.l = new r48(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new r48(4);
        this.i = new r48(fod.a);
        this.j = new r48(4);
        this.n = new r48();
        this.o = new r48();
        this.p = new r48(8);
        this.q = new r48();
        this.r = new r48();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = dkc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            hd3 hd3Var = (hd3) ja4Var;
            boolean a = this.a.a(hd3Var);
            if (a) {
                long j = hd3Var.d;
                if (this.Q) {
                    this.R = j;
                    z21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        z21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((hd3) ja4Var).d;
                if (this.M) {
                    this.O = j3;
                    z21Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        z21Var.a = j4;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
            z = a;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i < sparseArray.size()) {
                kq6 kq6Var = (kq6) sparseArray.valueAt(i);
                kq6Var.d0.getClass();
                ydc ydcVar = kq6Var.W;
                if (ydcVar != null) {
                    ydcVar.a(kq6Var.d0, kq6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        long q0;
        int i;
        rd rdVar = new rd((byte) 15);
        r48 r48Var = (r48) rdVar.c;
        hd3 hd3Var = (hd3) ja4Var;
        long j = hd3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        hd3Var.d(r48Var.a, 0, 4, false);
        long C = r48Var.C();
        rdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = rdVar.b + 1;
                rdVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                hd3Var.d(r48Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (r48Var.a[0] & 255);
            } else {
                long q02 = rdVar.q0(hd3Var);
                long j3 = rdVar.b;
                if (q02 != Long.MIN_VALUE && (i2 == 0 || j3 + q02 < j)) {
                    while (true) {
                        int i5 = (rdVar.b > (j3 + q02) ? 1 : (rdVar.b == (j3 + q02) ? 0 : -1));
                        if (i5 < 0) {
                            if (rdVar.q0(hd3Var) == Long.MIN_VALUE || (q0 = rdVar.q0(hd3Var)) < 0 || q0 > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) q0;
                                hd3Var.a(i6, false);
                                rdVar.b += i6;
                            }
                        } else if (i5 == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        dd3 dd3Var = this.a;
        dd3Var.e = (byte) 0;
        dd3Var.b.clear();
        zkc zkcVar = dd3Var.c;
        zkcVar.a = false;
        zkcVar.b = 0;
        zkc zkcVar2 = this.b;
        zkcVar2.a = false;
        zkcVar2.b = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i < sparseArray.size()) {
                ydc ydcVar = ((kq6) sparseArray.valueAt(i)).W;
                if (ydcVar != null) {
                    ydcVar.b = false;
                    ydcVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        if (this.g) {
            ka4Var = new dl4(ka4Var, this.h);
        }
        this.q0 = ka4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw u48.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw u48.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.kq6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lq6.i(kq6, long, int, int, int):void");
    }

    public final hq6 k(int i) {
        hq6 hq6Var = this.A;
        if (hq6Var != null) {
            return hq6Var;
        }
        throw u48.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((kq6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        ka4 ka4Var = this.q0;
                        ka4Var.getClass();
                        ka4Var.B();
                        this.z = false;
                        return;
                    }
                }
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        ka4 ka4Var = this.q0;
        ka4Var.getClass();
        ka4Var.l0(new td0(this.x));
        this.C = true;
    }

    public final void n(hd3 hd3Var, int i) {
        r48 r48Var = this.k;
        if (r48Var.c >= i) {
            return;
        }
        byte[] bArr = r48Var.a;
        if (bArr.length < i) {
            r48Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = r48Var.a;
        int i2 = r48Var.c;
        hd3Var.c(bArr2, i2, i - i2, false);
        r48Var.M(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    public final long p(long j) {
        long j2 = this.v;
        if (j2 != -9223372036854775807L) {
            String str = dkc.a;
            return dkc.b0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw u48.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.kq6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lq6.q(kq6):void");
    }

    public final int r(hd3 hd3Var, kq6 kq6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(kq6Var.c)) {
            s(hd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(kq6Var.c) && !"S_TEXT/SSA".equals(kq6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(kq6Var.c)) {
                s(hd3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (kq6Var.X) {
                kq6Var.e0.getClass();
                or4 h = ecd.h(hd3Var, i, kq6Var.e0);
                kq6Var.e0 = h;
                kq6Var.d0.g(h);
                kq6Var.X = false;
                l();
            }
            p9c p9cVar = kq6Var.d0;
            boolean z4 = this.k0;
            r48 r48Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = kq6Var.j;
                r48 r48Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        hd3Var.c(r48Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = r48Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw u48.a("Extension bit is set in signal byte", null);
                        }
                    }
                    byte b2 = this.o0;
                    if ((b2 & 1) == 1) {
                        if ((b2 & 2) == 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.d0 |= 1073741824;
                        if (!this.p0) {
                            r48 r48Var3 = this.p;
                            hd3Var.c(r48Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = r48Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            r48Var2.N(0);
                            p9cVar.b(r48Var2, 1, 1);
                            this.i0++;
                            r48Var3.N(0);
                            p9cVar.b(r48Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                hd3Var.c(r48Var2.a, 0, 1, false);
                                this.h0++;
                                r48Var2.N(0);
                                this.n0 = r48Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            r48Var2.K(i7);
                            hd3Var.c(r48Var2.a, 0, i7, false);
                            this.h0 += i7;
                            short s2 = (short) ((this.n0 / 2) + 1);
                            int i8 = (s2 * 6) + 2;
                            ByteBuffer byteBuffer = this.s;
                            if (byteBuffer == null || byteBuffer.capacity() < i8) {
                                this.s = ByteBuffer.allocate(i8);
                            }
                            this.s.position(0);
                            this.s.putShort(s2);
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                s = this.n0;
                                if (i9 >= s) {
                                    break;
                                }
                                int E = r48Var2.E();
                                int i11 = i9 % 2;
                                int i12 = i5;
                                ByteBuffer byteBuffer2 = this.s;
                                int i13 = E - i10;
                                if (i11 == 0) {
                                    byteBuffer2.putShort((short) i13);
                                } else {
                                    byteBuffer2.putInt(i13);
                                }
                                i9++;
                                i10 = E;
                                i5 = i12;
                            }
                            i2 = i5;
                            int i14 = (i - this.h0) - i10;
                            int i15 = s % 2;
                            ByteBuffer byteBuffer3 = this.s;
                            if (i15 == 1) {
                                byteBuffer3.putInt(i14);
                            } else {
                                byteBuffer3.putShort((short) i14);
                                this.s.putInt(0);
                            }
                            byte[] array = this.s.array();
                            r48 r48Var4 = this.q;
                            r48Var4.L(i8, array);
                            p9cVar.b(r48Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = kq6Var.k;
                    if (bArr2 != null) {
                        r48Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(kq6Var.c)) {
                    z2 = z;
                } else if (kq6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (r48Var.c + i) - this.h0;
                    r48Var2.K(4);
                    byte[] bArr3 = r48Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    p9cVar.b(r48Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + r48Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(kq6Var.c) && !"V_MPEGH/ISO/HEVC".equals(kq6Var.c)) {
                if (kq6Var.W != null) {
                    if (r48Var.c != 0) {
                        z5 = false;
                    }
                    u4f.p(z5);
                    kq6Var.W.c(hd3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = r48Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        p9cVar.e(f2, r48Var);
                    } else {
                        f2 = p9cVar.f(hd3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                r48 r48Var5 = this.j;
                byte[] bArr4 = r48Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = kq6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, r48Var.a());
                        hd3Var.c(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            r48Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        r48Var5.N(0);
                        this.j0 = r48Var5.E();
                        r48 r48Var6 = this.i;
                        r48Var6.N(0);
                        p9cVar.e(4, r48Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = r48Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            p9cVar.e(f, r48Var);
                        } else {
                            f = p9cVar.f(hd3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(kq6Var.c)) {
                r48 r48Var7 = this.l;
                r48Var7.N(0);
                p9cVar.e(4, r48Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(hd3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(hd3 hd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        r48 r48Var = this.o;
        byte[] bArr2 = r48Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            r48Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        hd3Var.c(r48Var.a, bArr.length, i, false);
        r48Var.N(0);
        r48Var.M(length);
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
