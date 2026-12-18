package defpackage;

import j$.util.Objects;
public final class pq9 {
    public final qi0 a;
    public final int b;
    public final qi0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public pq9(qi0 qi0Var, qi0 qi0Var2, int i) {
        this.a = qi0Var;
        this.b = i;
        this.c = qi0Var2;
    }

    public static void b(qi0 qi0Var) {
        boolean z;
        byte b = qi0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            qi0Var.n = (byte) 1;
            qi0Var.x();
        }
    }

    public static boolean k(qi0 qi0Var) {
        if (qi0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(qi0 qi0Var, long j) {
        qi0Var.H = true;
        if (qi0Var instanceof f4c) {
            f4c f4cVar = (f4c) qi0Var;
            nif.q(f4cVar.H);
            f4cVar.f0 = j;
        }
    }

    public final void a(qi0 qi0Var, vg3 vg3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != qi0Var && this.c != qi0Var) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        if (!k(qi0Var)) {
            return;
        }
        if (qi0Var == ((qi0) vg3Var.e)) {
            vg3Var.f = null;
            vg3Var.e = null;
            vg3Var.a = true;
        }
        b(qi0Var);
        if (qi0Var.n != 1) {
            z2 = false;
        }
        nif.q(z2);
        qi0Var.c.b();
        qi0Var.n = (byte) 0;
        qi0Var.r = null;
        qi0Var.s = null;
        qi0Var.H = false;
        qi0Var.o();
        qi0Var.K = null;
        qi0Var.L = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        qi0 qi0Var = this.c;
        if (qi0Var != null && k(qi0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final qi0 d(y57 y57Var) {
        o9a o9aVar;
        if (y57Var != null && (o9aVar = y57Var.c[this.b]) != null) {
            qi0 qi0Var = this.a;
            if (qi0Var.r == o9aVar) {
                return qi0Var;
            }
            qi0 qi0Var2 = this.c;
            if (qi0Var2 != null && qi0Var2.r == o9aVar) {
                return qi0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(y57 y57Var, qi0 qi0Var) {
        if (qi0Var != null) {
            o9a[] o9aVarArr = y57Var.c;
            int i = this.b;
            o9a o9aVar = o9aVarArr[i];
            o9a o9aVar2 = qi0Var.r;
            if (o9aVar2 != null) {
                if (o9aVar2 == o9aVar) {
                    if (o9aVar != null && !qi0Var.k()) {
                        y57 y57Var2 = y57Var.m;
                        if (y57Var.g.f && y57Var2 != null && y57Var2.e && ((qi0Var instanceof f4c) || (qi0Var instanceof js7) || qi0Var.y >= y57Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    y57Var = y57Var.m;
                    if (y57Var == null) {
                        return false;
                    }
                } while (!Objects.equals(y57Var.c[i], qi0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        qi0 qi0Var = this.a;
        if (k(qi0Var)) {
            z = qi0Var.l();
        } else {
            z = true;
        }
        qi0 qi0Var2 = this.c;
        if (qi0Var2 != null && qi0Var2.n != 0) {
            return z & qi0Var2.l();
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

    public final boolean h(y57 y57Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(y57Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(y57Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(y57 y57Var) {
        if (d(y57Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            qi0 qi0Var = this.c;
            qi0Var.getClass();
            if (qi0Var.n != 0) {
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
                qi0 qi0Var = this.a;
                if (qi0Var.n != 0) {
                    z2 = false;
                }
                nif.q(z2);
                qi0Var.c.b();
                qi0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            qi0 qi0Var2 = this.c;
            qi0Var2.getClass();
            if (qi0Var2.n != 0) {
                z2 = false;
            }
            nif.q(z2);
            qi0Var2.c.b();
            qi0Var2.v();
            this.f = false;
        }
    }

    public final int m(qi0 qi0Var, y57 y57Var, sw6 sw6Var, vg3 vg3Var) {
        qi0 qi0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        o9a[] o9aVarArr = y57Var.c;
        if (qi0Var == null || qi0Var.n == 0 || (qi0Var == (qi0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (qi0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        o9a o9aVar = qi0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (o9aVar != o9aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean r = sw6Var.r(i2);
        if (!r || objArr != null) {
            if (!qi0Var.H) {
                id4 id4Var = ((id4[]) sw6Var.d)[i2];
                if (id4Var != null) {
                    i = id4Var.length();
                } else {
                    i = 0;
                }
                ew4[] ew4VarArr = new ew4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    id4Var.getClass();
                    ew4VarArr[i3] = id4Var.i(i3);
                }
                o9a o9aVar2 = o9aVarArr[i2];
                o9aVar2.getClass();
                qi0Var.C(ew4VarArr, o9aVar2, y57Var.e(), y57Var.p, y57Var.g.a);
                return 3;
            } else if (!qi0Var.l()) {
                return 0;
            } else {
                a(qi0Var, vg3Var);
                if (!r || g()) {
                    if (qi0Var == qi0Var2) {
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
        qi0 qi0Var = this.c;
        if (qi0Var == null || qi0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        qi0 qi0Var = this.a;
        byte b2 = qi0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            nif.q(z);
            qi0Var.n = (byte) 2;
            qi0Var.w();
            return;
        }
        qi0 qi0Var2 = this.c;
        if (qi0Var2 != null && (b = qi0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            nif.q(z);
            qi0Var2.n = (byte) 2;
            qi0Var2.w();
        }
    }
}
