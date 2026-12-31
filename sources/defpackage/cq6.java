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
public final class cq6 implements w94 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public yp6 A;
    public bq6 B;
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
    public final ub3 a;
    public int[] a0;
    public final lkf b;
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
    public final shb h;
    public int h0;
    public final h48 i;
    public int i0;
    public final h48 j;
    public int j0;
    public final h48 k;
    public boolean k0;
    public final h48 l;
    public boolean l0;
    public final h48 m;
    public boolean m0;
    public final h48 n;
    public short n0;
    public final h48 o;
    public byte o0;
    public final h48 p;
    public boolean p0;
    public final h48 q;
    public y94 q0;
    public final h48 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = pjf.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        vp1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        vp1.p(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public cq6(shb shbVar, int i) {
        boolean z;
        ub3 ub3Var = new ub3();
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
        this.a = ub3Var;
        ub3Var.d = new b93(this);
        this.h = shbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new lkf();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new h48(4);
        this.l = new h48(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new h48(4);
        this.i = new h48(jpg.a);
        this.j = new h48(4);
        this.n = new h48();
        this.o = new h48();
        this.p = new h48(8);
        this.q = new h48();
        this.r = new h48();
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
        a7i.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = pjf.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            ec3 ec3Var = (ec3) x94Var;
            boolean a = this.a.a(ec3Var);
            if (a) {
                long j = ec3Var.d;
                if (this.Q) {
                    this.R = j;
                    d31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        d31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((ec3) x94Var).d;
                if (this.M) {
                    this.O = j3;
                    d31Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        d31Var.a = j4;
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
                bq6 bq6Var = (bq6) sparseArray.valueAt(i);
                bq6Var.d0.getClass();
                hdf hdfVar = bq6Var.W;
                if (hdfVar != null) {
                    hdfVar.a(bq6Var.d0, bq6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        long V;
        int i;
        pe peVar = new pe((byte) 16);
        h48 h48Var = (h48) peVar.c;
        ec3 ec3Var = (ec3) x94Var;
        long j = ec3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        ec3Var.f(h48Var.a, 0, 4, false);
        long C = h48Var.C();
        peVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = peVar.b + 1;
                peVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                ec3Var.f(h48Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (h48Var.a[0] & 255);
            } else {
                long V2 = peVar.V(ec3Var);
                long j3 = peVar.b;
                if (V2 != Long.MIN_VALUE && (i2 == 0 || j3 + V2 < j)) {
                    while (true) {
                        int i5 = (peVar.b > (j3 + V2) ? 1 : (peVar.b == (j3 + V2) ? 0 : -1));
                        if (i5 < 0) {
                            if (peVar.V(ec3Var) == Long.MIN_VALUE || (V = peVar.V(ec3Var)) < 0 || V > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) V;
                                ec3Var.a(i6, false);
                                peVar.b += i6;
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
        ub3 ub3Var = this.a;
        ub3Var.e = (byte) 0;
        ub3Var.b.clear();
        lkf lkfVar = ub3Var.c;
        lkfVar.a = false;
        lkfVar.b = 0;
        lkf lkfVar2 = this.b;
        lkfVar2.a = false;
        lkfVar2.b = 0;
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
                hdf hdfVar = ((bq6) sparseArray.valueAt(i)).W;
                if (hdfVar != null) {
                    hdfVar.b = false;
                    hdfVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        if (this.g) {
            y94Var = new gk4(y94Var, this.h);
        }
        this.q0 = y94Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw k48.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw k48.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.bq6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq6.i(bq6, long, int, int, int):void");
    }

    public final yp6 k(int i) {
        yp6 yp6Var = this.A;
        if (yp6Var != null) {
            return yp6Var;
        }
        throw k48.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((bq6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        y94 y94Var = this.q0;
                        y94Var.getClass();
                        y94Var.O0();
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
        y94 y94Var = this.q0;
        y94Var.getClass();
        y94Var.S1(new ke0(this.x));
        this.C = true;
    }

    public final void n(ec3 ec3Var, int i) {
        h48 h48Var = this.k;
        if (h48Var.c >= i) {
            return;
        }
        byte[] bArr = h48Var.a;
        if (bArr.length < i) {
            h48Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = h48Var.a;
        int i2 = h48Var.c;
        ec3Var.e(bArr2, i2, i - i2, false);
        h48Var.M(i);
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
            String str = pjf.a;
            return pjf.g0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw k48.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.bq6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq6.q(bq6):void");
    }

    public final int r(ec3 ec3Var, bq6 bq6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(bq6Var.c)) {
            s(ec3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(bq6Var.c) && !"S_TEXT/SSA".equals(bq6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(bq6Var.c)) {
                s(ec3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (bq6Var.X) {
                bq6Var.e0.getClass();
                qq4 h = vcg.h(ec3Var, i, bq6Var.e0);
                bq6Var.e0 = h;
                bq6Var.d0.g(h);
                bq6Var.X = false;
                l();
            }
            m8f m8fVar = bq6Var.d0;
            boolean z4 = this.k0;
            h48 h48Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = bq6Var.j;
                h48 h48Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        ec3Var.e(h48Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = h48Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw k48.a("Extension bit is set in signal byte", null);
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
                            h48 h48Var3 = this.p;
                            ec3Var.e(h48Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = h48Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            h48Var2.N(0);
                            m8fVar.b(h48Var2, 1, 1);
                            this.i0++;
                            h48Var3.N(0);
                            m8fVar.b(h48Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                ec3Var.e(h48Var2.a, 0, 1, false);
                                this.h0++;
                                h48Var2.N(0);
                                this.n0 = h48Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            h48Var2.K(i7);
                            ec3Var.e(h48Var2.a, 0, i7, false);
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
                                int E = h48Var2.E();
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
                            h48 h48Var4 = this.q;
                            h48Var4.L(i8, array);
                            m8fVar.b(h48Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = bq6Var.k;
                    if (bArr2 != null) {
                        h48Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(bq6Var.c)) {
                    z2 = z;
                } else if (bq6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (h48Var.c + i) - this.h0;
                    h48Var2.K(4);
                    byte[] bArr3 = h48Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    m8fVar.b(h48Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + h48Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(bq6Var.c) && !"V_MPEGH/ISO/HEVC".equals(bq6Var.c)) {
                if (bq6Var.W != null) {
                    if (h48Var.c != 0) {
                        z5 = false;
                    }
                    a7i.q(z5);
                    bq6Var.W.c(ec3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = h48Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        m8fVar.e(f2, h48Var);
                    } else {
                        f2 = m8fVar.f(ec3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                h48 h48Var5 = this.j;
                byte[] bArr4 = h48Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = bq6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, h48Var.a());
                        ec3Var.e(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            h48Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        h48Var5.N(0);
                        this.j0 = h48Var5.E();
                        h48 h48Var6 = this.i;
                        h48Var6.N(0);
                        m8fVar.e(4, h48Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = h48Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            m8fVar.e(f, h48Var);
                        } else {
                            f = m8fVar.f(ec3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(bq6Var.c)) {
                h48 h48Var7 = this.l;
                h48Var7.N(0);
                m8fVar.e(4, h48Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(ec3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(ec3 ec3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        h48 h48Var = this.o;
        byte[] bArr2 = h48Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            h48Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ec3Var.e(h48Var.a, bArr.length, i, false);
        h48Var.N(0);
        h48Var.M(length);
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
