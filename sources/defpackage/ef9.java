package defpackage;

import j$.util.Objects;
public final class ef9 {
    public final oi0 a;
    public final int b;
    public final oi0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ef9(oi0 oi0Var, oi0 oi0Var2, int i) {
        this.a = oi0Var;
        this.b = i;
        this.c = oi0Var2;
    }

    public static void b(oi0 oi0Var) {
        boolean z;
        byte b = oi0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            oi0Var.n = (byte) 1;
            oi0Var.x();
        }
    }

    public static boolean k(oi0 oi0Var) {
        if (oi0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(oi0 oi0Var, long j) {
        oi0Var.H = true;
        if (oi0Var instanceof vse) {
            vse vseVar = (vse) oi0Var;
            a7i.q(vseVar.H);
            vseVar.f0 = j;
        }
    }

    public final void a(oi0 oi0Var, gd3 gd3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != oi0Var && this.c != oi0Var) {
            z = false;
        } else {
            z = true;
        }
        a7i.q(z);
        if (!k(oi0Var)) {
            return;
        }
        if (oi0Var == ((oi0) gd3Var.e)) {
            gd3Var.f = null;
            gd3Var.e = null;
            gd3Var.a = true;
        }
        b(oi0Var);
        if (oi0Var.n != 1) {
            z2 = false;
        }
        a7i.q(z2);
        oi0Var.c.j();
        oi0Var.n = (byte) 0;
        oi0Var.r = null;
        oi0Var.s = null;
        oi0Var.H = false;
        oi0Var.o();
        oi0Var.K = null;
        oi0Var.L = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        oi0 oi0Var = this.c;
        if (oi0Var != null && k(oi0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final oi0 d(qx6 qx6Var) {
        ax9 ax9Var;
        if (qx6Var != null && (ax9Var = qx6Var.c[this.b]) != null) {
            oi0 oi0Var = this.a;
            if (oi0Var.r == ax9Var) {
                return oi0Var;
            }
            oi0 oi0Var2 = this.c;
            if (oi0Var2 != null && oi0Var2.r == ax9Var) {
                return oi0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(qx6 qx6Var, oi0 oi0Var) {
        if (oi0Var != null) {
            ax9[] ax9VarArr = qx6Var.c;
            int i = this.b;
            ax9 ax9Var = ax9VarArr[i];
            ax9 ax9Var2 = oi0Var.r;
            if (ax9Var2 != null) {
                if (ax9Var2 == ax9Var) {
                    if (ax9Var != null && !oi0Var.k()) {
                        qx6 qx6Var2 = qx6Var.m;
                        if (qx6Var.g.f && qx6Var2 != null && qx6Var2.e && ((oi0Var instanceof vse) || (oi0Var instanceof nj7) || oi0Var.y >= qx6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    qx6Var = qx6Var.m;
                    if (qx6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(qx6Var.c[i], oi0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        oi0 oi0Var = this.a;
        if (k(oi0Var)) {
            z = oi0Var.l();
        } else {
            z = true;
        }
        oi0 oi0Var2 = this.c;
        if (oi0Var2 != null && oi0Var2.n != 0) {
            return z & oi0Var2.l();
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

    public final boolean h(qx6 qx6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(qx6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(qx6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(qx6 qx6Var) {
        if (d(qx6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            oi0 oi0Var = this.c;
            oi0Var.getClass();
            if (oi0Var.n != 0) {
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
                oi0 oi0Var = this.a;
                if (oi0Var.n != 0) {
                    z2 = false;
                }
                a7i.q(z2);
                oi0Var.c.j();
                oi0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            oi0 oi0Var2 = this.c;
            oi0Var2.getClass();
            if (oi0Var2.n != 0) {
                z2 = false;
            }
            a7i.q(z2);
            oi0Var2.c.j();
            oi0Var2.v();
            this.f = false;
        }
    }

    public final int m(oi0 oi0Var, qx6 qx6Var, mo6 mo6Var, gd3 gd3Var) {
        oi0 oi0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        ax9[] ax9VarArr = qx6Var.c;
        if (oi0Var == null || oi0Var.n == 0 || (oi0Var == (oi0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (oi0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ax9 ax9Var = oi0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (ax9Var != ax9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean u = mo6Var.u(i2);
        if (!u || objArr != null) {
            if (!oi0Var.H) {
                r84 r84Var = ((r84[]) mo6Var.d)[i2];
                if (r84Var != null) {
                    i = r84Var.length();
                } else {
                    i = 0;
                }
                qq4[] qq4VarArr = new qq4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    r84Var.getClass();
                    qq4VarArr[i3] = r84Var.i(i3);
                }
                ax9 ax9Var2 = ax9VarArr[i2];
                ax9Var2.getClass();
                oi0Var.C(qq4VarArr, ax9Var2, qx6Var.e(), qx6Var.p, qx6Var.g.a);
                return 3;
            } else if (!oi0Var.l()) {
                return 0;
            } else {
                a(oi0Var, gd3Var);
                if (!u || g()) {
                    if (oi0Var == oi0Var2) {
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
        oi0 oi0Var = this.c;
        if (oi0Var == null || oi0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        oi0 oi0Var = this.a;
        byte b2 = oi0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            a7i.q(z);
            oi0Var.n = (byte) 2;
            oi0Var.w();
            return;
        }
        oi0 oi0Var2 = this.c;
        if (oi0Var2 != null && (b = oi0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            a7i.q(z);
            oi0Var2.n = (byte) 2;
            oi0Var2.w();
        }
    }
}
