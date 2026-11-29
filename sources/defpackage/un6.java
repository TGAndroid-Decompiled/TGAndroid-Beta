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
public final class un6 implements h94 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public qn6 A;
    public tn6 B;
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
    public final gc3 a;
    public int[] a0;
    public final egc b;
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
    public final qhb h;
    public int h0;
    public final n08 i;
    public int i0;
    public final n08 j;
    public int j0;
    public final n08 k;
    public boolean k0;
    public final n08 l;
    public boolean l0;
    public final n08 m;
    public boolean m0;
    public final n08 n;
    public short n0;
    public final n08 o;
    public byte o0;
    public final n08 p;
    public boolean p0;
    public final n08 q;
    public j94 q0;
    public final n08 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = ifc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        bq1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        bq1.q(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public un6(qhb qhbVar, int i) {
        boolean z;
        gc3 gc3Var = new gc3();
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
        this.a = gc3Var;
        gc3Var.d = new ci4(this, (byte) 14);
        this.h = qhbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new egc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new n08(4);
        this.l = new n08(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new n08(4);
        this.i = new n08(bjd.a);
        this.j = new n08(4);
        this.n = new n08();
        this.o = new n08();
        this.p = new n08(8);
        this.q = new n08();
        this.r = new n08();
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
        kze.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = ifc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            kc3 kc3Var = (kc3) i94Var;
            boolean a = this.a.a(kc3Var);
            if (a) {
                long j = kc3Var.d;
                if (this.Q) {
                    this.R = j;
                    v21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        v21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((kc3) i94Var).d;
                if (this.M) {
                    this.O = j3;
                    v21Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        v21Var.a = j4;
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
                tn6 tn6Var = (tn6) sparseArray.valueAt(i);
                tn6Var.d0.getClass();
                h9c h9cVar = tn6Var.W;
                if (h9cVar != null) {
                    h9cVar.a(tn6Var.d0, tn6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(i94 i94Var) {
        long p0;
        int i;
        ee eeVar = new ee((byte) 16);
        n08 n08Var = (n08) eeVar.c;
        kc3 kc3Var = (kc3) i94Var;
        long j = kc3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        kc3Var.d(n08Var.a, 0, 4, false);
        long C = n08Var.C();
        eeVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = eeVar.b + 1;
                eeVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                kc3Var.d(n08Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (n08Var.a[0] & 255);
            } else {
                long p02 = eeVar.p0(kc3Var);
                long j3 = eeVar.b;
                if (p02 != Long.MIN_VALUE && (i2 == 0 || j3 + p02 < j)) {
                    while (true) {
                        int i5 = (eeVar.b > (j3 + p02) ? 1 : (eeVar.b == (j3 + p02) ? 0 : -1));
                        if (i5 < 0) {
                            if (eeVar.p0(kc3Var) == Long.MIN_VALUE || (p0 = eeVar.p0(kc3Var)) < 0 || p0 > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) p0;
                                kc3Var.a(i6, false);
                                eeVar.b += i6;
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
        gc3 gc3Var = this.a;
        gc3Var.e = (byte) 0;
        gc3Var.b.clear();
        egc egcVar = gc3Var.c;
        egcVar.a = false;
        egcVar.b = 0;
        egc egcVar2 = this.b;
        egcVar2.a = false;
        egcVar2.b = 0;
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
                h9c h9cVar = ((tn6) sparseArray.valueAt(i)).W;
                if (h9cVar != null) {
                    h9cVar.b = false;
                    h9cVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        if (this.g) {
            j94Var = new bj4(j94Var, this.h);
        }
        this.q0 = j94Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw q08.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw q08.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.tn6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un6.i(tn6, long, int, int, int):void");
    }

    public final qn6 k(int i) {
        qn6 qn6Var = this.A;
        if (qn6Var != null) {
            return qn6Var;
        }
        throw q08.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((tn6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        j94 j94Var = this.q0;
                        j94Var.getClass();
                        j94Var.B();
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
        j94 j94Var = this.q0;
        j94Var.getClass();
        j94Var.m0(new qd0(this.x));
        this.C = true;
    }

    public final void n(kc3 kc3Var, int i) {
        n08 n08Var = this.k;
        if (n08Var.c >= i) {
            return;
        }
        byte[] bArr = n08Var.a;
        if (bArr.length < i) {
            n08Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = n08Var.a;
        int i2 = n08Var.c;
        kc3Var.c(bArr2, i2, i - i2, false);
        n08Var.M(i);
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
            String str = ifc.a;
            return ifc.b0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw q08.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.tn6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un6.q(tn6):void");
    }

    public final int r(kc3 kc3Var, tn6 tn6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(tn6Var.c)) {
            s(kc3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(tn6Var.c) && !"S_TEXT/SSA".equals(tn6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(tn6Var.c)) {
                s(kc3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (tn6Var.X) {
                tn6Var.e0.getClass();
                np4 h = b7d.h(kc3Var, i, tn6Var.e0);
                tn6Var.e0 = h;
                tn6Var.d0.g(h);
                tn6Var.X = false;
                l();
            }
            y4c y4cVar = tn6Var.d0;
            boolean z4 = this.k0;
            n08 n08Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = tn6Var.j;
                n08 n08Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        kc3Var.c(n08Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = n08Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw q08.a("Extension bit is set in signal byte", null);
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
                            n08 n08Var3 = this.p;
                            kc3Var.c(n08Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = n08Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            n08Var2.N(0);
                            y4cVar.b(n08Var2, 1, 1);
                            this.i0++;
                            n08Var3.N(0);
                            y4cVar.b(n08Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                kc3Var.c(n08Var2.a, 0, 1, false);
                                this.h0++;
                                n08Var2.N(0);
                                this.n0 = n08Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            n08Var2.K(i7);
                            kc3Var.c(n08Var2.a, 0, i7, false);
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
                                int E = n08Var2.E();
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
                            n08 n08Var4 = this.q;
                            n08Var4.L(i8, array);
                            y4cVar.b(n08Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = tn6Var.k;
                    if (bArr2 != null) {
                        n08Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(tn6Var.c)) {
                    z2 = z;
                } else if (tn6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (n08Var.c + i) - this.h0;
                    n08Var2.K(4);
                    byte[] bArr3 = n08Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    y4cVar.b(n08Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + n08Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(tn6Var.c) && !"V_MPEGH/ISO/HEVC".equals(tn6Var.c)) {
                if (tn6Var.W != null) {
                    if (n08Var.c != 0) {
                        z5 = false;
                    }
                    kze.p(z5);
                    tn6Var.W.c(kc3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = n08Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        y4cVar.e(f2, n08Var);
                    } else {
                        f2 = y4cVar.f(kc3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                n08 n08Var5 = this.j;
                byte[] bArr4 = n08Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = tn6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, n08Var.a());
                        kc3Var.c(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            n08Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        n08Var5.N(0);
                        this.j0 = n08Var5.E();
                        n08 n08Var6 = this.i;
                        n08Var6.N(0);
                        y4cVar.e(4, n08Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = n08Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            y4cVar.e(f, n08Var);
                        } else {
                            f = y4cVar.f(kc3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(tn6Var.c)) {
                n08 n08Var7 = this.l;
                n08Var7.N(0);
                y4cVar.e(4, n08Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(kc3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(kc3 kc3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        n08 n08Var = this.o;
        byte[] bArr2 = n08Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            n08Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        kc3Var.c(n08Var.a, bArr.length, i, false);
        n08Var.N(0);
        n08Var.M(length);
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
