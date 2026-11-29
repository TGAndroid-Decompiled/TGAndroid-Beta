package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class g09 implements h94 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public hl4 i;
    public j94 j;
    public boolean k;
    public final wvb a = new wvb(0);
    public final n08 c = new n08(4096);
    public final SparseArray b = new SparseArray();
    public final e09 d = new e09((byte) 0);

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        fw3 fw3Var;
        e09 e09Var = this.d;
        wvb wvbVar = e09Var.b;
        this.j.getClass();
        long j5 = ((kc3) i94Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !e09Var.d) {
            n08 n08Var = e09Var.c;
            if (!e09Var.f) {
                kc3 kc3Var = (kc3) i94Var;
                long j7 = kc3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (kc3Var.d != j8) {
                    v21Var.a = j8;
                    return 1;
                }
                n08Var.K(min);
                kc3Var.f = 0;
                kc3Var.d(n08Var.a, 0, min, false);
                int i2 = n08Var.b;
                int i3 = n08Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (e09.b(i3, n08Var.a) == 442) {
                        n08Var.N(i3 + 4);
                        long c = e09.c(n08Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                e09Var.h = j6;
                e09Var.f = true;
                return 0;
            } else if (e09Var.h == -9223372036854775807L) {
                e09Var.a((kc3) i94Var);
                return 0;
            } else if (!e09Var.e) {
                kc3 kc3Var2 = (kc3) i94Var;
                int min2 = (int) Math.min(20000L, kc3Var2.c);
                if (kc3Var2.d != 0) {
                    v21Var.a = 0L;
                    return 1;
                }
                n08Var.K(min2);
                kc3Var2.f = 0;
                kc3Var2.d(n08Var.a, 0, min2, false);
                int i4 = n08Var.b;
                int i5 = n08Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (e09.b(i4, n08Var.a) == 442) {
                        n08Var.N(i4 + 4);
                        long c2 = e09.c(n08Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                e09Var.g = j6;
                e09Var.e = true;
                return 0;
            } else {
                long j9 = e09Var.g;
                if (j9 == -9223372036854775807L) {
                    e09Var.a((kc3) i94Var);
                    return 0;
                }
                e09Var.i = wvbVar.c(e09Var.h) - wvbVar.b(j9);
                e09Var.a((kc3) i94Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = e09Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                hl4 hl4Var = new hl4(new Object(), new pk4(wvbVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = hl4Var;
                this.j.m0(hl4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new qd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        hl4 hl4Var2 = this.i;
        if (hl4Var2 != null && hl4Var2.c != null) {
            return hl4Var2.a((kc3) i94Var, v21Var);
        }
        kc3 kc3Var3 = (kc3) i94Var;
        kc3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - kc3Var3.e();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        n08 n08Var2 = this.c;
        if (!kc3Var3.d(n08Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        n08Var2.N(r2);
        int m = n08Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            kc3Var3.d(n08Var2.a, r2, 10, r2);
            n08Var2.N(9);
            kc3Var3.m((n08Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            kc3Var3.d(n08Var2.a, r2, 2, r2);
            n08Var2.N(r2);
            kc3Var3.m(n08Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            kc3Var3.m(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            f09 f09Var = (f09) sparseArray.get(i6);
            if (!this.e) {
                if (f09Var == null) {
                    if (i6 == 189) {
                        fw3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = kc3Var3.d;
                    } else if ((m & 224) == 192) {
                        fw3Var = new gk7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = kc3Var3.d;
                    } else if ((m & 240) == 224) {
                        fw3Var = new sf5(null, "video/mp2p");
                        this.g = r3;
                        this.h = kc3Var3.d;
                    } else {
                        fw3Var = null;
                    }
                    if (fw3Var != null) {
                        fw3Var.h(this.j, new m9c(i6, 256));
                        f09Var = new f09(fw3Var, this.a);
                        sparseArray.put(i6, f09Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (kc3Var3.d > j4) {
                    this.e = r3;
                    this.j.B();
                }
            }
            kc3Var3.d(n08Var2.a, r2, 2, r2);
            n08Var2.N(r2);
            int H = n08Var2.H() + 6;
            if (f09Var == null) {
                kc3Var3.m(H, r2);
                return r2;
            }
            n08Var2.K(H);
            kc3Var3.c(n08Var2.a, r2, H, r2);
            n08Var2.N(6);
            fw3 fw3Var2 = f09Var.a;
            ze1 ze1Var = f09Var.c;
            n08Var2.k(r2, 3, ze1Var.b);
            ze1Var.l(r2);
            ze1Var.n(8);
            f09Var.d = ze1Var.e();
            f09Var.e = ze1Var.e();
            ze1Var.n(6);
            n08Var2.k(r2, ze1Var.f(8), ze1Var.b);
            ze1Var.l(r2);
            wvb wvbVar2 = f09Var.b;
            if (f09Var.d) {
                ze1Var.n(4);
                ze1Var.n(r3);
                ze1Var.n(r3);
                long f = (ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15);
                ze1Var.n(r3);
                if (!f09Var.f && f09Var.e) {
                    ze1Var.n(4);
                    ze1Var.n(r3);
                    ze1Var.n(r3);
                    ze1Var.n(r3);
                    wvbVar2.b((ze1Var.f(3) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15));
                    f09Var.f = r3;
                }
                j3 = wvbVar2.b(f);
            } else {
                j3 = j;
            }
            fw3Var2.g(4, j3);
            fw3Var2.b(n08Var2);
            fw3Var2.e();
            n08Var2.M(n08Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(i94 i94Var) {
        byte[] bArr = new byte[14];
        kc3 kc3Var = (kc3) i94Var;
        kc3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            kc3Var.a(bArr[13] & 7, false);
            kc3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        wvb wvbVar = this.a;
        boolean z2 = true;
        if (wvbVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = wvbVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            wvbVar.g(j2);
        }
        hl4 hl4Var = this.i;
        if (hl4Var != null) {
            hl4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                f09 f09Var = (f09) sparseArray.valueAt(i);
                f09Var.f = false;
                f09Var.a.d();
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
        this.j = j94Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((f09) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
