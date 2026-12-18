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
public final class ly6 implements pe4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public hy6 A;
    public ky6 B;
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
    public final jf3 a;
    public int[] a0;
    public final lwc b;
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
    public final wwb h;
    public int h0;
    public final jd8 i;
    public int i0;
    public final jd8 j;
    public int j0;
    public final jd8 k;
    public boolean k0;
    public final jd8 l;
    public boolean l0;
    public final jd8 m;
    public boolean m0;
    public final jd8 n;
    public short n0;
    public final jd8 o;
    public byte o0;
    public final jd8 p;
    public boolean p0;
    public final jd8 q;
    public re4 q0;
    public final jd8 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = ovc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        fr1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        fr1.p(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public ly6(wwb wwbVar, int i) {
        boolean z;
        jf3 jf3Var = new jf3();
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
        this.a = jf3Var;
        jf3Var.d = new ah3(this);
        this.h = wwbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new lwc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new jd8(4);
        this.l = new jd8(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new jd8(4);
        this.i = new jd8(h1e.c);
        this.j = new jd8(4);
        this.n = new jd8();
        this.o = new jd8();
        this.p = new jd8(8);
        this.q = new jd8();
        this.r = new jd8();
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
        nif.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = ovc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            tf3 tf3Var = (tf3) qe4Var;
            boolean a = this.a.a(tf3Var);
            if (a) {
                long j = tf3Var.d;
                if (this.Q) {
                    this.R = j;
                    w31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        w31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((tf3) qe4Var).d;
                if (this.M) {
                    this.O = j3;
                    w31Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        w31Var.a = j4;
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
                ky6 ky6Var = (ky6) sparseArray.valueAt(i);
                ky6Var.d0.getClass();
                hpc hpcVar = ky6Var.W;
                if (hpcVar != null) {
                    hpcVar.a(ky6Var.d0, ky6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        long v02;
        int i;
        rd rdVar = new rd((byte) 14);
        jd8 jd8Var = (jd8) rdVar.c;
        tf3 tf3Var = (tf3) qe4Var;
        long j = tf3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        tf3Var.l(jd8Var.a, 0, 4, false);
        long C = jd8Var.C();
        rdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = rdVar.b + 1;
                rdVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                tf3Var.l(jd8Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (jd8Var.a[0] & 255);
            } else {
                long v03 = rdVar.v0(tf3Var);
                long j3 = rdVar.b;
                if (v03 != Long.MIN_VALUE && (i2 == 0 || j3 + v03 < j)) {
                    while (true) {
                        int i5 = (rdVar.b > (j3 + v03) ? 1 : (rdVar.b == (j3 + v03) ? 0 : -1));
                        if (i5 < 0) {
                            if (rdVar.v0(tf3Var) == Long.MIN_VALUE || (v02 = rdVar.v0(tf3Var)) < 0 || v02 > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) v02;
                                tf3Var.a(i6, false);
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
        jf3 jf3Var = this.a;
        jf3Var.e = (byte) 0;
        jf3Var.b.clear();
        lwc lwcVar = jf3Var.c;
        lwcVar.a = false;
        lwcVar.b = 0;
        lwc lwcVar2 = this.b;
        lwcVar2.a = false;
        lwcVar2.b = 0;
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
                hpc hpcVar = ((ky6) sparseArray.valueAt(i)).W;
                if (hpcVar != null) {
                    hpcVar.b = false;
                    hpcVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        if (this.g) {
            re4Var = new pp4(re4Var, this.h);
        }
        this.q0 = re4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw md8.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw md8.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.ky6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly6.i(ky6, long, int, int, int):void");
    }

    public final hy6 k(int i) {
        hy6 hy6Var = this.A;
        if (hy6Var != null) {
            return hy6Var;
        }
        throw md8.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((ky6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        re4 re4Var = this.q0;
                        re4Var.getClass();
                        re4Var.E0();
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
        re4 re4Var = this.q0;
        re4Var.getClass();
        re4Var.S1(new ke0(this.x));
        this.C = true;
    }

    public final void n(tf3 tf3Var, int i) {
        jd8 jd8Var = this.k;
        if (jd8Var.c >= i) {
            return;
        }
        byte[] bArr = jd8Var.a;
        if (bArr.length < i) {
            jd8Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = jd8Var.a;
        int i2 = jd8Var.c;
        tf3Var.f(bArr2, i2, i - i2, false);
        jd8Var.M(i);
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
            String str = ovc.a;
            return ovc.g0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw md8.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.ky6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly6.q(ky6):void");
    }

    public final int r(tf3 tf3Var, ky6 ky6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(ky6Var.c)) {
            s(tf3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(ky6Var.c) && !"S_TEXT/SSA".equals(ky6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(ky6Var.c)) {
                s(tf3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (ky6Var.X) {
                ky6Var.e0.getClass();
                ew4 j = oqc.j(tf3Var, i, ky6Var.e0);
                ky6Var.e0 = j;
                ky6Var.d0.g(j);
                ky6Var.X = false;
                l();
            }
            rkc rkcVar = ky6Var.d0;
            boolean z4 = this.k0;
            jd8 jd8Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = ky6Var.j;
                jd8 jd8Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        tf3Var.f(jd8Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = jd8Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw md8.a("Extension bit is set in signal byte", null);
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
                            jd8 jd8Var3 = this.p;
                            tf3Var.f(jd8Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = jd8Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            jd8Var2.N(0);
                            rkcVar.b(jd8Var2, 1, 1);
                            this.i0++;
                            jd8Var3.N(0);
                            rkcVar.b(jd8Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                tf3Var.f(jd8Var2.a, 0, 1, false);
                                this.h0++;
                                jd8Var2.N(0);
                                this.n0 = jd8Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            jd8Var2.K(i7);
                            tf3Var.f(jd8Var2.a, 0, i7, false);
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
                                int E = jd8Var2.E();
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
                            jd8 jd8Var4 = this.q;
                            jd8Var4.L(i8, array);
                            rkcVar.b(jd8Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = ky6Var.k;
                    if (bArr2 != null) {
                        jd8Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(ky6Var.c)) {
                    z2 = z;
                } else if (ky6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (jd8Var.c + i) - this.h0;
                    jd8Var2.K(4);
                    byte[] bArr3 = jd8Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    rkcVar.b(jd8Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + jd8Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(ky6Var.c) && !"V_MPEGH/ISO/HEVC".equals(ky6Var.c)) {
                if (ky6Var.W != null) {
                    if (jd8Var.c != 0) {
                        z5 = false;
                    }
                    nif.q(z5);
                    ky6Var.W.c(tf3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = jd8Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        rkcVar.e(f2, jd8Var);
                    } else {
                        f2 = rkcVar.f(tf3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                jd8 jd8Var5 = this.j;
                byte[] bArr4 = jd8Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = ky6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, jd8Var.a());
                        tf3Var.f(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            jd8Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        jd8Var5.N(0);
                        this.j0 = jd8Var5.E();
                        jd8 jd8Var6 = this.i;
                        jd8Var6.N(0);
                        rkcVar.e(4, jd8Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = jd8Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            rkcVar.e(f, jd8Var);
                        } else {
                            f = rkcVar.f(tf3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(ky6Var.c)) {
                jd8 jd8Var7 = this.l;
                jd8Var7.N(0);
                rkcVar.e(4, jd8Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(tf3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(tf3 tf3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        jd8 jd8Var = this.o;
        byte[] bArr2 = jd8Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            jd8Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        tf3Var.f(jd8Var.a, bArr.length, i, false);
        jd8Var.N(0);
        jd8Var.M(length);
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
