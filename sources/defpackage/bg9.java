package defpackage;

import j$.util.Objects;
public final class bg9 {
    public final th0 a;
    public final int b;
    public final th0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public bg9(th0 th0Var, th0 th0Var2, int i) {
        this.a = th0Var;
        this.b = i;
        this.c = th0Var2;
    }

    public static void b(th0 th0Var) {
        boolean z;
        byte b = th0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            th0Var.n = (byte) 1;
            th0Var.x();
        }
    }

    public static boolean k(th0 th0Var) {
        if (th0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(th0 th0Var, long j) {
        th0Var.E = true;
        if (th0Var instanceof urb) {
            urb urbVar = (urb) th0Var;
            v2f.p(urbVar.E);
            urbVar.c0 = j;
        }
    }

    public final void a(th0 th0Var, fe3 fe3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != th0Var && this.c != th0Var) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        if (!k(th0Var)) {
            return;
        }
        if (th0Var == ((th0) fe3Var.e)) {
            fe3Var.f = null;
            fe3Var.e = null;
            fe3Var.a = true;
        }
        b(th0Var);
        if (th0Var.n != 1) {
            z2 = false;
        }
        v2f.p(z2);
        th0Var.c.i();
        th0Var.n = (byte) 0;
        th0Var.r = null;
        th0Var.s = null;
        th0Var.E = false;
        th0Var.q();
        th0Var.H = null;
        th0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        th0 th0Var = this.c;
        if (th0Var != null && k(th0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final th0 d(wx6 wx6Var) {
        ky9 ky9Var;
        if (wx6Var != null && (ky9Var = wx6Var.c[this.b]) != null) {
            th0 th0Var = this.a;
            if (th0Var.r == ky9Var) {
                return th0Var;
            }
            th0 th0Var2 = this.c;
            if (th0Var2 != null && th0Var2.r == ky9Var) {
                return th0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(wx6 wx6Var, th0 th0Var) {
        if (th0Var != null) {
            ky9[] ky9VarArr = wx6Var.c;
            int i = this.b;
            ky9 ky9Var = ky9VarArr[i];
            ky9 ky9Var2 = th0Var.r;
            if (ky9Var2 != null) {
                if (ky9Var2 == ky9Var) {
                    if (ky9Var != null && !th0Var.m()) {
                        wx6 wx6Var2 = wx6Var.m;
                        if (wx6Var.g.f && wx6Var2 != null && wx6Var2.e && ((th0Var instanceof urb) || (th0Var instanceof fk7) || th0Var.y >= wx6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    wx6Var = wx6Var.m;
                    if (wx6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(wx6Var.c[i], th0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        th0 th0Var = this.a;
        if (k(th0Var)) {
            z = th0Var.n();
        } else {
            z = true;
        }
        th0 th0Var2 = this.c;
        if (th0Var2 != null && th0Var2.n != 0) {
            return z & th0Var2.n();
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

    public final boolean h(wx6 wx6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(wx6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(wx6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(wx6 wx6Var) {
        if (d(wx6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            th0 th0Var = this.c;
            th0Var.getClass();
            if (th0Var.n != 0) {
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
                th0 th0Var = this.a;
                if (th0Var.n != 0) {
                    z2 = false;
                }
                v2f.p(z2);
                th0Var.c.i();
                th0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            th0 th0Var2 = this.c;
            th0Var2.getClass();
            if (th0Var2.n != 0) {
                z2 = false;
            }
            v2f.p(z2);
            th0Var2.c.i();
            th0Var2.v();
            this.f = false;
        }
    }

    public final int m(th0 th0Var, wx6 wx6Var, b8c b8cVar, fe3 fe3Var) {
        th0 th0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        ky9[] ky9VarArr = wx6Var.c;
        if (th0Var == null || th0Var.n == 0 || (th0Var == (th0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (th0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ky9 ky9Var = th0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (ky9Var != ky9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = b8cVar.q(i2);
        if (!q || objArr != null) {
            if (!th0Var.E) {
                g94 g94Var = ((g94[]) b8cVar.d)[i2];
                if (g94Var != null) {
                    i = g94Var.length();
                } else {
                    i = 0;
                }
                er4[] er4VarArr = new er4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    g94Var.getClass();
                    er4VarArr[i3] = g94Var.i(i3);
                }
                ky9 ky9Var2 = ky9VarArr[i2];
                ky9Var2.getClass();
                th0Var.C(er4VarArr, ky9Var2, wx6Var.e(), wx6Var.p, wx6Var.g.a);
                return 3;
            } else if (!th0Var.n()) {
                return 0;
            } else {
                a(th0Var, fe3Var);
                if (!q || g()) {
                    if (th0Var == th0Var2) {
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
        th0 th0Var = this.c;
        if (th0Var == null || th0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        th0 th0Var = this.a;
        byte b2 = th0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            v2f.p(z);
            th0Var.n = (byte) 2;
            th0Var.w();
            return;
        }
        th0 th0Var2 = this.c;
        if (th0Var2 != null && (b = th0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            v2f.p(z);
            th0Var2.n = (byte) 2;
            th0Var2.w();
        }
    }
}
