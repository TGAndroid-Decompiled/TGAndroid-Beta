package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class k49 implements ea4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public fn4 i;
    public ga4 j;
    public boolean k;
    public final h0c a = new h0c(0);
    public final l48 c = new l48(4096);
    public final SparseArray b = new SparseArray();
    public final i49 d = new i49((byte) 0);

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        fx3 fx3Var;
        i49 i49Var = this.d;
        h0c h0cVar = i49Var.b;
        this.j.getClass();
        long j5 = ((bd3) fa4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !i49Var.d) {
            l48 l48Var = i49Var.c;
            if (!i49Var.f) {
                bd3 bd3Var = (bd3) fa4Var;
                long j7 = bd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (bd3Var.d != j8) {
                    u21Var.a = j8;
                    return 1;
                }
                l48Var.K(min);
                bd3Var.f = 0;
                bd3Var.d(l48Var.a, 0, min, false);
                int i2 = l48Var.b;
                int i3 = l48Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (i49.b(i3, l48Var.a) == 442) {
                        l48Var.N(i3 + 4);
                        long c = i49.c(l48Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                i49Var.h = j6;
                i49Var.f = true;
                return 0;
            } else if (i49Var.h == -9223372036854775807L) {
                i49Var.a((bd3) fa4Var);
                return 0;
            } else if (!i49Var.e) {
                bd3 bd3Var2 = (bd3) fa4Var;
                int min2 = (int) Math.min(20000L, bd3Var2.c);
                if (bd3Var2.d != 0) {
                    u21Var.a = 0L;
                    return 1;
                }
                l48Var.K(min2);
                bd3Var2.f = 0;
                bd3Var2.d(l48Var.a, 0, min2, false);
                int i4 = l48Var.b;
                int i5 = l48Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (i49.b(i4, l48Var.a) == 442) {
                        l48Var.N(i4 + 4);
                        long c2 = i49.c(l48Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                i49Var.g = j6;
                i49Var.e = true;
                return 0;
            } else {
                long j9 = i49Var.g;
                if (j9 == -9223372036854775807L) {
                    i49Var.a((bd3) fa4Var);
                    return 0;
                }
                i49Var.i = h0cVar.c(i49Var.h) - h0cVar.b(j9);
                i49Var.a((bd3) fa4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = i49Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                fn4 fn4Var = new fn4(new Object(), new nm4(h0cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = fn4Var;
                this.j.m0(fn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new od0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        fn4 fn4Var2 = this.i;
        if (fn4Var2 != null && fn4Var2.c != null) {
            return fn4Var2.a((bd3) fa4Var, u21Var);
        }
        bd3 bd3Var3 = (bd3) fa4Var;
        bd3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - bd3Var3.e();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        l48 l48Var2 = this.c;
        if (!bd3Var3.d(l48Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        l48Var2.N(r2);
        int m = l48Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            bd3Var3.d(l48Var2.a, r2, 10, r2);
            l48Var2.N(9);
            bd3Var3.l((l48Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            bd3Var3.d(l48Var2.a, r2, 2, r2);
            l48Var2.N(r2);
            bd3Var3.l(l48Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            bd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            j49 j49Var = (j49) sparseArray.get(i6);
            if (!this.e) {
                if (j49Var == null) {
                    if (i6 == 189) {
                        fx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = bd3Var3.d;
                    } else if ((m & 224) == 192) {
                        fx3Var = new pm7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = bd3Var3.d;
                    } else if ((m & 240) == 224) {
                        fx3Var = new ci5(null, "video/mp2p");
                        this.g = r3;
                        this.h = bd3Var3.d;
                    } else {
                        fx3Var = null;
                    }
                    if (fx3Var != null) {
                        fx3Var.h(this.j, new ydc(i6, 256));
                        j49Var = new j49(fx3Var, this.a);
                        sparseArray.put(i6, j49Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (bd3Var3.d > j4) {
                    this.e = r3;
                    this.j.B();
                }
            }
            bd3Var3.d(l48Var2.a, r2, 2, r2);
            l48Var2.N(r2);
            int H = l48Var2.H() + 6;
            if (j49Var == null) {
                bd3Var3.l(H, r2);
                return r2;
            }
            l48Var2.K(H);
            bd3Var3.c(l48Var2.a, r2, H, r2);
            l48Var2.N(6);
            fx3 fx3Var2 = j49Var.a;
            af1 af1Var = j49Var.c;
            l48Var2.k(r2, 3, af1Var.b);
            af1Var.l(r2);
            af1Var.n(8);
            j49Var.d = af1Var.e();
            j49Var.e = af1Var.e();
            af1Var.n(6);
            l48Var2.k(r2, af1Var.f(8), af1Var.b);
            af1Var.l(r2);
            h0c h0cVar2 = j49Var.b;
            if (j49Var.d) {
                af1Var.n(4);
                af1Var.n(r3);
                af1Var.n(r3);
                long f = (af1Var.f(3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15);
                af1Var.n(r3);
                if (!j49Var.f && j49Var.e) {
                    af1Var.n(4);
                    af1Var.n(r3);
                    af1Var.n(r3);
                    af1Var.n(r3);
                    h0cVar2.b((af1Var.f(3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15));
                    j49Var.f = r3;
                }
                j3 = h0cVar2.b(f);
            } else {
                j3 = j;
            }
            fx3Var2.g(4, j3);
            fx3Var2.b(l48Var2);
            fx3Var2.e();
            l48Var2.M(l48Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        byte[] bArr = new byte[14];
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            bd3Var.a(bArr[13] & 7, false);
            bd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        h0c h0cVar = this.a;
        boolean z2 = true;
        if (h0cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = h0cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            h0cVar.g(j2);
        }
        fn4 fn4Var = this.i;
        if (fn4Var != null) {
            fn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                j49 j49Var = (j49) sparseArray.valueAt(i);
                j49Var.f = false;
                j49Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.j = ga4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((j49) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
