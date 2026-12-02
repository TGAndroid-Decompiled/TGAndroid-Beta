package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class c39 implements fa4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public wm4 i;
    public ha4 j;
    public boolean k;
    public final syb a = new syb(0);
    public final d38 c = new d38(4096);
    public final SparseArray b = new SparseArray();
    public final a39 d = new a39((byte) 0);

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        dx3 dx3Var;
        a39 a39Var = this.d;
        syb sybVar = a39Var.b;
        this.j.getClass();
        long j5 = ((bd3) ga4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !a39Var.d) {
            d38 d38Var = a39Var.c;
            if (!a39Var.f) {
                bd3 bd3Var = (bd3) ga4Var;
                long j7 = bd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (bd3Var.d != j8) {
                    t21Var.a = j8;
                    return 1;
                }
                d38Var.K(min);
                bd3Var.f = 0;
                bd3Var.d(d38Var.a, 0, min, false);
                int i2 = d38Var.b;
                int i3 = d38Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (a39.b(i3, d38Var.a) == 442) {
                        d38Var.N(i3 + 4);
                        long c = a39.c(d38Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                a39Var.h = j6;
                a39Var.f = true;
                return 0;
            } else if (a39Var.h == -9223372036854775807L) {
                a39Var.a((bd3) ga4Var);
                return 0;
            } else if (!a39Var.e) {
                bd3 bd3Var2 = (bd3) ga4Var;
                int min2 = (int) Math.min(20000L, bd3Var2.c);
                if (bd3Var2.d != 0) {
                    t21Var.a = 0L;
                    return 1;
                }
                d38Var.K(min2);
                bd3Var2.f = 0;
                bd3Var2.d(d38Var.a, 0, min2, false);
                int i4 = d38Var.b;
                int i5 = d38Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (a39.b(i4, d38Var.a) == 442) {
                        d38Var.N(i4 + 4);
                        long c2 = a39.c(d38Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                a39Var.g = j6;
                a39Var.e = true;
                return 0;
            } else {
                long j9 = a39Var.g;
                if (j9 == -9223372036854775807L) {
                    a39Var.a((bd3) ga4Var);
                    return 0;
                }
                a39Var.i = sybVar.c(a39Var.h) - sybVar.b(j9);
                a39Var.a((bd3) ga4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = a39Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                wm4 wm4Var = new wm4(new Object(), new em4(sybVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = wm4Var;
                this.j.m0(wm4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new nd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        wm4 wm4Var2 = this.i;
        if (wm4Var2 != null && wm4Var2.c != null) {
            return wm4Var2.a((bd3) ga4Var, t21Var);
        }
        bd3 bd3Var3 = (bd3) ga4Var;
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
        d38 d38Var2 = this.c;
        if (!bd3Var3.d(d38Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        d38Var2.N(r2);
        int m = d38Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            bd3Var3.d(d38Var2.a, r2, 10, r2);
            d38Var2.N(9);
            bd3Var3.l((d38Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            bd3Var3.d(d38Var2.a, r2, 2, r2);
            d38Var2.N(r2);
            bd3Var3.l(d38Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            bd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            b39 b39Var = (b39) sparseArray.get(i6);
            if (!this.e) {
                if (b39Var == null) {
                    if (i6 == 189) {
                        dx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = bd3Var3.d;
                    } else if ((m & 224) == 192) {
                        dx3Var = new em7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = bd3Var3.d;
                    } else if ((m & 240) == 224) {
                        dx3Var = new th5(null, "video/mp2p");
                        this.g = r3;
                        this.h = bd3Var3.d;
                    } else {
                        dx3Var = null;
                    }
                    if (dx3Var != null) {
                        dx3Var.h(this.j, new jcc(i6, 256));
                        b39Var = new b39(dx3Var, this.a);
                        sparseArray.put(i6, b39Var);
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
            bd3Var3.d(d38Var2.a, r2, 2, r2);
            d38Var2.N(r2);
            int H = d38Var2.H() + 6;
            if (b39Var == null) {
                bd3Var3.l(H, r2);
                return r2;
            }
            d38Var2.K(H);
            bd3Var3.c(d38Var2.a, r2, H, r2);
            d38Var2.N(6);
            dx3 dx3Var2 = b39Var.a;
            ze1 ze1Var = b39Var.c;
            d38Var2.k(r2, 3, ze1Var.b);
            ze1Var.l(r2);
            ze1Var.n(8);
            b39Var.d = ze1Var.e();
            b39Var.e = ze1Var.e();
            ze1Var.n(6);
            d38Var2.k(r2, ze1Var.f(8), ze1Var.b);
            ze1Var.l(r2);
            syb sybVar2 = b39Var.b;
            if (b39Var.d) {
                ze1Var.n(4);
                ze1Var.n(r3);
                ze1Var.n(r3);
                long f = (ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15);
                ze1Var.n(r3);
                if (!b39Var.f && b39Var.e) {
                    ze1Var.n(4);
                    ze1Var.n(r3);
                    ze1Var.n(r3);
                    ze1Var.n(r3);
                    sybVar2.b((ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15));
                    b39Var.f = r3;
                }
                j3 = sybVar2.b(f);
            } else {
                j3 = j;
            }
            dx3Var2.g(4, j3);
            dx3Var2.b(d38Var2);
            dx3Var2.e();
            d38Var2.M(d38Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        byte[] bArr = new byte[14];
        bd3 bd3Var = (bd3) ga4Var;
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
        syb sybVar = this.a;
        boolean z2 = true;
        if (sybVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = sybVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            sybVar.g(j2);
        }
        wm4 wm4Var = this.i;
        if (wm4Var != null) {
            wm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                b39 b39Var = (b39) sparseArray.valueAt(i);
                b39Var.f = false;
                b39Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.j = ha4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((b39) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
