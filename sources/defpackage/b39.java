package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class b39 implements ea4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public vm4 i;
    public ga4 j;
    public boolean k;
    public final ryb a = new ryb(0);
    public final c38 c = new c38(4096);
    public final SparseArray b = new SparseArray();
    public final z29 d = new z29((byte) 0);

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        dx3 dx3Var;
        z29 z29Var = this.d;
        ryb rybVar = z29Var.b;
        this.j.getClass();
        long j5 = ((bd3) fa4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !z29Var.d) {
            c38 c38Var = z29Var.c;
            if (!z29Var.f) {
                bd3 bd3Var = (bd3) fa4Var;
                long j7 = bd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (bd3Var.d != j8) {
                    t21Var.a = j8;
                    return 1;
                }
                c38Var.K(min);
                bd3Var.f = 0;
                bd3Var.d(c38Var.a, 0, min, false);
                int i2 = c38Var.b;
                int i3 = c38Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (z29.b(i3, c38Var.a) == 442) {
                        c38Var.N(i3 + 4);
                        long c = z29.c(c38Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                z29Var.h = j6;
                z29Var.f = true;
                return 0;
            } else if (z29Var.h == -9223372036854775807L) {
                z29Var.a((bd3) fa4Var);
                return 0;
            } else if (!z29Var.e) {
                bd3 bd3Var2 = (bd3) fa4Var;
                int min2 = (int) Math.min(20000L, bd3Var2.c);
                if (bd3Var2.d != 0) {
                    t21Var.a = 0L;
                    return 1;
                }
                c38Var.K(min2);
                bd3Var2.f = 0;
                bd3Var2.d(c38Var.a, 0, min2, false);
                int i4 = c38Var.b;
                int i5 = c38Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (z29.b(i4, c38Var.a) == 442) {
                        c38Var.N(i4 + 4);
                        long c2 = z29.c(c38Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                z29Var.g = j6;
                z29Var.e = true;
                return 0;
            } else {
                long j9 = z29Var.g;
                if (j9 == -9223372036854775807L) {
                    z29Var.a((bd3) fa4Var);
                    return 0;
                }
                z29Var.i = rybVar.c(z29Var.h) - rybVar.b(j9);
                z29Var.a((bd3) fa4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = z29Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                vm4 vm4Var = new vm4(new Object(), new dm4(rybVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = vm4Var;
                this.j.m0(vm4Var.a);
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
        vm4 vm4Var2 = this.i;
        if (vm4Var2 != null && vm4Var2.c != null) {
            return vm4Var2.a((bd3) fa4Var, t21Var);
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
        c38 c38Var2 = this.c;
        if (!bd3Var3.d(c38Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        c38Var2.N(r2);
        int m = c38Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            bd3Var3.d(c38Var2.a, r2, 10, r2);
            c38Var2.N(9);
            bd3Var3.l((c38Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            bd3Var3.d(c38Var2.a, r2, 2, r2);
            c38Var2.N(r2);
            bd3Var3.l(c38Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            bd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            a39 a39Var = (a39) sparseArray.get(i6);
            if (!this.e) {
                if (a39Var == null) {
                    if (i6 == 189) {
                        dx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = bd3Var3.d;
                    } else if ((m & 224) == 192) {
                        dx3Var = new dm7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = bd3Var3.d;
                    } else if ((m & 240) == 224) {
                        dx3Var = new sh5(null, "video/mp2p");
                        this.g = r3;
                        this.h = bd3Var3.d;
                    } else {
                        dx3Var = null;
                    }
                    if (dx3Var != null) {
                        dx3Var.h(this.j, new icc(i6, 256));
                        a39Var = new a39(dx3Var, this.a);
                        sparseArray.put(i6, a39Var);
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
            bd3Var3.d(c38Var2.a, r2, 2, r2);
            c38Var2.N(r2);
            int H = c38Var2.H() + 6;
            if (a39Var == null) {
                bd3Var3.l(H, r2);
                return r2;
            }
            c38Var2.K(H);
            bd3Var3.c(c38Var2.a, r2, H, r2);
            c38Var2.N(6);
            dx3 dx3Var2 = a39Var.a;
            ze1 ze1Var = a39Var.c;
            c38Var2.k(r2, 3, ze1Var.b);
            ze1Var.l(r2);
            ze1Var.n(8);
            a39Var.d = ze1Var.e();
            a39Var.e = ze1Var.e();
            ze1Var.n(6);
            c38Var2.k(r2, ze1Var.f(8), ze1Var.b);
            ze1Var.l(r2);
            ryb rybVar2 = a39Var.b;
            if (a39Var.d) {
                ze1Var.n(4);
                ze1Var.n(r3);
                ze1Var.n(r3);
                long f = (ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15);
                ze1Var.n(r3);
                if (!a39Var.f && a39Var.e) {
                    ze1Var.n(4);
                    ze1Var.n(r3);
                    ze1Var.n(r3);
                    ze1Var.n(r3);
                    rybVar2.b((ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15));
                    a39Var.f = r3;
                }
                j3 = rybVar2.b(f);
            } else {
                j3 = j;
            }
            dx3Var2.g(4, j3);
            dx3Var2.b(c38Var2);
            dx3Var2.e();
            c38Var2.M(c38Var2.a.length);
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
        ryb rybVar = this.a;
        boolean z2 = true;
        if (rybVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = rybVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            rybVar.g(j2);
        }
        vm4 vm4Var = this.i;
        if (vm4Var != null) {
            vm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                a39 a39Var = (a39) sparseArray.valueAt(i);
                a39Var.f = false;
                a39Var.a.d();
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
        this.j = ga4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((a39) sparseArray.valueAt(i)).a.f();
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
