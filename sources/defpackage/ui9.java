package defpackage;

import j$.util.Objects;
public final class ui9 {
    public final di0 a;
    public final int b;
    public final di0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ui9(di0 di0Var, di0 di0Var2, int i) {
        this.a = di0Var;
        this.b = i;
        this.c = di0Var2;
    }

    public static void b(di0 di0Var) {
        boolean z;
        byte b = di0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
            di0Var.n = (byte) 1;
            di0Var.x();
        }
    }

    public static boolean k(di0 di0Var) {
        if (di0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(di0 di0Var, long j) {
        di0Var.E = true;
        if (di0Var instanceof kub) {
            kub kubVar = (kub) di0Var;
            p5f.p(kubVar.E);
            kubVar.c0 = j;
        }
    }

    public final void a(di0 di0Var, pe3 pe3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != di0Var && this.c != di0Var) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        if (!k(di0Var)) {
            return;
        }
        if (di0Var == ((di0) pe3Var.e)) {
            pe3Var.f = null;
            pe3Var.e = null;
            pe3Var.a = true;
        }
        b(di0Var);
        if (di0Var.n != 1) {
            z2 = false;
        }
        p5f.p(z2);
        di0Var.c.b();
        di0Var.n = (byte) 0;
        di0Var.r = null;
        di0Var.s = null;
        di0Var.E = false;
        di0Var.q();
        di0Var.H = null;
        di0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        di0 di0Var = this.c;
        if (di0Var != null && k(di0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final di0 d(rz6 rz6Var) {
        x0a x0aVar;
        if (rz6Var != null && (x0aVar = rz6Var.c[this.b]) != null) {
            di0 di0Var = this.a;
            if (di0Var.r == x0aVar) {
                return di0Var;
            }
            di0 di0Var2 = this.c;
            if (di0Var2 != null && di0Var2.r == x0aVar) {
                return di0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(rz6 rz6Var, di0 di0Var) {
        if (di0Var != null) {
            x0a[] x0aVarArr = rz6Var.c;
            int i = this.b;
            x0a x0aVar = x0aVarArr[i];
            x0a x0aVar2 = di0Var.r;
            if (x0aVar2 != null) {
                if (x0aVar2 == x0aVar) {
                    if (x0aVar != null && !di0Var.m()) {
                        rz6 rz6Var2 = rz6Var.m;
                        if (rz6Var.g.f && rz6Var2 != null && rz6Var2.e && ((di0Var instanceof kub) || (di0Var instanceof cm7) || di0Var.y >= rz6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    rz6Var = rz6Var.m;
                    if (rz6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(rz6Var.c[i], di0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        di0 di0Var = this.a;
        if (k(di0Var)) {
            z = di0Var.n();
        } else {
            z = true;
        }
        di0 di0Var2 = this.c;
        if (di0Var2 != null && di0Var2.n != 0) {
            return z & di0Var2.n();
        }
        return z;
    }

    public final boolean g() {
        byte b = this.d;
        if (b != 2 && b != 5 && b != 3 && b != 4) {
            return false;
        }
        return true;
    }

    public final boolean h(rz6 rz6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(rz6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(rz6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(rz6 rz6Var) {
        if (d(rz6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            di0 di0Var = this.c;
            di0Var.getClass();
            if (di0Var.n != 0) {
                return true;
            }
            return false;
        }
        return k(this.a);
    }

    public final void l(boolean z) {
        boolean z2 = true;
        if (z) {
            if (this.e) {
                di0 di0Var = this.a;
                if (di0Var.n != 0) {
                    z2 = false;
                }
                p5f.p(z2);
                di0Var.c.b();
                di0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            di0 di0Var2 = this.c;
            di0Var2.getClass();
            if (di0Var2.n != 0) {
                z2 = false;
            }
            p5f.p(z2);
            di0Var2.c.b();
            di0Var2.v();
            this.f = false;
        }
    }

    public final int m(di0 di0Var, rz6 rz6Var, pac pacVar, pe3 pe3Var) {
        di0 di0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        x0a[] x0aVarArr = rz6Var.c;
        if (di0Var == null || di0Var.n == 0 || (di0Var == (di0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (di0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        x0a x0aVar = di0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (x0aVar != x0aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = pacVar.q(i2);
        if (!q || objArr != null) {
            if (!di0Var.E) {
                n94 n94Var = ((n94[]) pacVar.d)[i2];
                if (n94Var != null) {
                    i = n94Var.length();
                } else {
                    i = 0;
                }
                ur4[] ur4VarArr = new ur4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    n94Var.getClass();
                    ur4VarArr[i3] = n94Var.i(i3);
                }
                x0a x0aVar2 = x0aVarArr[i2];
                x0aVar2.getClass();
                di0Var.C(ur4VarArr, x0aVar2, rz6Var.e(), rz6Var.p, rz6Var.g.a);
                return 3;
            } else if (!di0Var.n()) {
                return 0;
            } else {
                a(di0Var, pe3Var);
                if (!q || g()) {
                    if (di0Var == di0Var2) {
                        z = true;
                    }
                    l(z);
                    return 1;
                }
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        di0 di0Var = this.c;
        if (di0Var == null || di0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        di0 di0Var = this.a;
        byte b2 = di0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            p5f.p(z);
            di0Var.n = (byte) 2;
            di0Var.w();
            return;
        }
        di0 di0Var2 = this.c;
        if (di0Var2 != null && (b = di0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            p5f.p(z);
            di0Var2.n = (byte) 2;
            di0Var2.w();
        }
    }
}
