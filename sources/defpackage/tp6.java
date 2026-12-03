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
public final class tp6 implements ea4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public pp6 A;
    public sp6 B;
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
    public final xc3 a;
    public int[] a0;
    public final cjc b;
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
    public final lkb h;
    public int h0;
    public final c38 i;
    public int i0;
    public final c38 j;
    public int j0;
    public final c38 k;
    public boolean k0;
    public final c38 l;
    public boolean l0;
    public final c38 m;
    public boolean m0;
    public final c38 n;
    public short n0;
    public final c38 o;
    public byte o0;
    public final c38 p;
    public boolean p0;
    public final c38 q;
    public ga4 q0;
    public final c38 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = gic.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        cq1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        cq1.q(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public tp6(lkb lkbVar, int i) {
        boolean z;
        xc3 xc3Var = new xc3();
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
        this.a = xc3Var;
        xc3Var.d = new nz3(this, (byte) 18);
        this.h = lkbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new cjc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new c38(4);
        this.l = new c38(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new c38(4);
        this.i = new c38(kmd.a);
        this.j = new c38(4);
        this.n = new c38();
        this.o = new c38();
        this.p = new c38(8);
        this.q = new c38();
        this.r = new c38();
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
        v2f.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = gic.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            bd3 bd3Var = (bd3) fa4Var;
            boolean a = this.a.a(bd3Var);
            if (a) {
                long j = bd3Var.d;
                if (this.Q) {
                    this.R = j;
                    t21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        t21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((bd3) fa4Var).d;
                if (this.M) {
                    this.O = j3;
                    t21Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        t21Var.a = j4;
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
                sp6 sp6Var = (sp6) sparseArray.valueAt(i);
                sp6Var.d0.getClass();
                dcc dccVar = sp6Var.W;
                if (dccVar != null) {
                    dccVar.a(sp6Var.d0, sp6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        long q0;
        int i;
        ld ldVar = new ld((byte) 15);
        c38 c38Var = (c38) ldVar.c;
        bd3 bd3Var = (bd3) fa4Var;
        long j = bd3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        bd3Var.d(c38Var.a, 0, 4, false);
        long C = c38Var.C();
        ldVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = ldVar.b + 1;
                ldVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                bd3Var.d(c38Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (c38Var.a[0] & 255);
            } else {
                long q02 = ldVar.q0(bd3Var);
                long j3 = ldVar.b;
                if (q02 != Long.MIN_VALUE && (i2 == 0 || j3 + q02 < j)) {
                    while (true) {
                        int i5 = (ldVar.b > (j3 + q02) ? 1 : (ldVar.b == (j3 + q02) ? 0 : -1));
                        if (i5 < 0) {
                            if (ldVar.q0(bd3Var) == Long.MIN_VALUE || (q0 = ldVar.q0(bd3Var)) < 0 || q0 > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) q0;
                                bd3Var.a(i6, false);
                                ldVar.b += i6;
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
        xc3 xc3Var = this.a;
        xc3Var.e = (byte) 0;
        xc3Var.b.clear();
        cjc cjcVar = xc3Var.c;
        cjcVar.a = false;
        cjcVar.b = 0;
        cjc cjcVar2 = this.b;
        cjcVar2.a = false;
        cjcVar2.b = 0;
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
                dcc dccVar = ((sp6) sparseArray.valueAt(i)).W;
                if (dccVar != null) {
                    dccVar.b = false;
                    dccVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if (this.g) {
            ga4Var = new pk4(ga4Var, this.h);
        }
        this.q0 = ga4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw f38.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw f38.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.sp6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp6.i(sp6, long, int, int, int):void");
    }

    public final pp6 k(int i) {
        pp6 pp6Var = this.A;
        if (pp6Var != null) {
            return pp6Var;
        }
        throw f38.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((sp6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        ga4 ga4Var = this.q0;
                        ga4Var.getClass();
                        ga4Var.B();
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
        ga4 ga4Var = this.q0;
        ga4Var.getClass();
        ga4Var.m0(new nd0(this.x));
        this.C = true;
    }

    public final void n(bd3 bd3Var, int i) {
        c38 c38Var = this.k;
        if (c38Var.c >= i) {
            return;
        }
        byte[] bArr = c38Var.a;
        if (bArr.length < i) {
            c38Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = c38Var.a;
        int i2 = c38Var.c;
        bd3Var.c(bArr2, i2, i - i2, false);
        c38Var.M(i);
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
            String str = gic.a;
            return gic.b0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw f38.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.sp6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp6.q(sp6):void");
    }

    public final int r(bd3 bd3Var, sp6 sp6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(sp6Var.c)) {
            s(bd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(sp6Var.c) && !"S_TEXT/SSA".equals(sp6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(sp6Var.c)) {
                s(bd3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (sp6Var.X) {
                sp6Var.e0.getClass();
                cr4 h = jad.h(bd3Var, i, sp6Var.e0);
                sp6Var.e0 = h;
                sp6Var.d0.g(h);
                sp6Var.X = false;
                l();
            }
            u7c u7cVar = sp6Var.d0;
            boolean z4 = this.k0;
            c38 c38Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = sp6Var.j;
                c38 c38Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        bd3Var.c(c38Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = c38Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw f38.a("Extension bit is set in signal byte", null);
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
                            c38 c38Var3 = this.p;
                            bd3Var.c(c38Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = c38Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            c38Var2.N(0);
                            u7cVar.b(c38Var2, 1, 1);
                            this.i0++;
                            c38Var3.N(0);
                            u7cVar.b(c38Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                bd3Var.c(c38Var2.a, 0, 1, false);
                                this.h0++;
                                c38Var2.N(0);
                                this.n0 = c38Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            c38Var2.K(i7);
                            bd3Var.c(c38Var2.a, 0, i7, false);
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
                                int E = c38Var2.E();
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
                            c38 c38Var4 = this.q;
                            c38Var4.L(i8, array);
                            u7cVar.b(c38Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = sp6Var.k;
                    if (bArr2 != null) {
                        c38Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(sp6Var.c)) {
                    z2 = z;
                } else if (sp6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (c38Var.c + i) - this.h0;
                    c38Var2.K(4);
                    byte[] bArr3 = c38Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    u7cVar.b(c38Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + c38Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(sp6Var.c) && !"V_MPEGH/ISO/HEVC".equals(sp6Var.c)) {
                if (sp6Var.W != null) {
                    if (c38Var.c != 0) {
                        z5 = false;
                    }
                    v2f.p(z5);
                    sp6Var.W.c(bd3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = c38Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        u7cVar.e(f2, c38Var);
                    } else {
                        f2 = u7cVar.f(bd3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                c38 c38Var5 = this.j;
                byte[] bArr4 = c38Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = sp6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, c38Var.a());
                        bd3Var.c(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            c38Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        c38Var5.N(0);
                        this.j0 = c38Var5.E();
                        c38 c38Var6 = this.i;
                        c38Var6.N(0);
                        u7cVar.e(4, c38Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = c38Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            u7cVar.e(f, c38Var);
                        } else {
                            f = u7cVar.f(bd3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(sp6Var.c)) {
                c38 c38Var7 = this.l;
                c38Var7.N(0);
                u7cVar.e(4, c38Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(bd3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(bd3 bd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        c38 c38Var = this.o;
        byte[] bArr2 = c38Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            c38Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        bd3Var.c(c38Var.a, bArr.length, i, false);
        c38Var.N(0);
        c38Var.M(length);
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
