package defpackage;

import j$.util.Objects;
public final class gh9 {
    public final th0 a;
    public final int b;
    public final th0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public gh9(th0 th0Var, th0 th0Var2, int i) {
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
            q4f.p(z);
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
        if (th0Var instanceof htb) {
            htb htbVar = (htb) th0Var;
            q4f.p(htbVar.E);
            htbVar.c0 = j;
        }
    }

    public final void a(th0 th0Var, ee3 ee3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != th0Var && this.c != th0Var) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        if (!k(th0Var)) {
            return;
        }
        if (th0Var == ((th0) ee3Var.e)) {
            ee3Var.f = null;
            ee3Var.e = null;
            ee3Var.a = true;
        }
        b(th0Var);
        if (th0Var.n != 1) {
            z2 = false;
        }
        q4f.p(z2);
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

    public final th0 d(hy6 hy6Var) {
        rz9 rz9Var;
        if (hy6Var != null && (rz9Var = hy6Var.c[this.b]) != null) {
            th0 th0Var = this.a;
            if (th0Var.r == rz9Var) {
                return th0Var;
            }
            th0 th0Var2 = this.c;
            if (th0Var2 != null && th0Var2.r == rz9Var) {
                return th0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(hy6 hy6Var, th0 th0Var) {
        if (th0Var != null) {
            rz9[] rz9VarArr = hy6Var.c;
            int i = this.b;
            rz9 rz9Var = rz9VarArr[i];
            rz9 rz9Var2 = th0Var.r;
            if (rz9Var2 != null) {
                if (rz9Var2 == rz9Var) {
                    if (rz9Var != null && !th0Var.m()) {
                        hy6 hy6Var2 = hy6Var.m;
                        if (hy6Var.g.f && hy6Var2 != null && hy6Var2.e && ((th0Var instanceof htb) || (th0Var instanceof qk7) || th0Var.y >= hy6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    hy6Var = hy6Var.m;
                    if (hy6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(hy6Var.c[i], th0Var.r));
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

    public final boolean h(hy6 hy6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(hy6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(hy6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(hy6 hy6Var) {
        if (d(hy6Var) != null) {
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
                q4f.p(z2);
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
            q4f.p(z2);
            th0Var2.c.i();
            th0Var2.v();
            this.f = false;
        }
    }

    public final int m(th0 th0Var, hy6 hy6Var, p9c p9cVar, ee3 ee3Var) {
        th0 th0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        rz9[] rz9VarArr = hy6Var.c;
        if (th0Var == null || th0Var.n == 0 || (th0Var == (th0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (th0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        rz9 rz9Var = th0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (rz9Var != rz9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = p9cVar.q(i2);
        if (!q || objArr != null) {
            if (!th0Var.E) {
                f94 f94Var = ((f94[]) p9cVar.d)[i2];
                if (f94Var != null) {
                    i = f94Var.length();
                } else {
                    i = 0;
                }
                mr4[] mr4VarArr = new mr4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    f94Var.getClass();
                    mr4VarArr[i3] = f94Var.i(i3);
                }
                rz9 rz9Var2 = rz9VarArr[i2];
                rz9Var2.getClass();
                th0Var.C(mr4VarArr, rz9Var2, hy6Var.e(), hy6Var.p, hy6Var.g.a);
                return 3;
            } else if (!th0Var.n()) {
                return 0;
            } else {
                a(th0Var, ee3Var);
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
            q4f.p(z);
            th0Var.n = (byte) 2;
            th0Var.w();
            return;
        }
        th0 th0Var2 = this.c;
        if (th0Var2 != null && (b = th0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            q4f.p(z);
            th0Var2.n = (byte) 2;
            th0Var2.w();
        }
    }
}
