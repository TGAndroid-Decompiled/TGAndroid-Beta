package defpackage;

import j$.util.Objects;
public final class li9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public li9(ei0 ei0Var, ei0 ei0Var2, int i) {
        this.a = ei0Var;
        this.b = i;
        this.c = ei0Var2;
    }

    public static void b(ei0 ei0Var) {
        boolean z;
        byte b = ei0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
            ei0Var.n = (byte) 1;
            ei0Var.x();
        }
    }

    public static boolean k(ei0 ei0Var) {
        if (ei0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(ei0 ei0Var, long j) {
        ei0Var.E = true;
        if (ei0Var instanceof fub) {
            fub fubVar = (fub) ei0Var;
            g5f.p(fubVar.E);
            fubVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, ne3 ne3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != ei0Var && this.c != ei0Var) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        if (!k(ei0Var)) {
            return;
        }
        if (ei0Var == ((ei0) ne3Var.e)) {
            ne3Var.f = null;
            ne3Var.e = null;
            ne3Var.a = true;
        }
        b(ei0Var);
        if (ei0Var.n != 1) {
            z2 = false;
        }
        g5f.p(z2);
        ei0Var.c.b();
        ei0Var.n = (byte) 0;
        ei0Var.r = null;
        ei0Var.s = null;
        ei0Var.E = false;
        ei0Var.q();
        ei0Var.H = null;
        ei0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        ei0 ei0Var = this.c;
        if (ei0Var != null && k(ei0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final ei0 d(fz6 fz6Var) {
        o0a o0aVar;
        if (fz6Var != null && (o0aVar = fz6Var.c[this.b]) != null) {
            ei0 ei0Var = this.a;
            if (ei0Var.r == o0aVar) {
                return ei0Var;
            }
            ei0 ei0Var2 = this.c;
            if (ei0Var2 != null && ei0Var2.r == o0aVar) {
                return ei0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(fz6 fz6Var, ei0 ei0Var) {
        if (ei0Var != null) {
            o0a[] o0aVarArr = fz6Var.c;
            int i = this.b;
            o0a o0aVar = o0aVarArr[i];
            o0a o0aVar2 = ei0Var.r;
            if (o0aVar2 != null) {
                if (o0aVar2 == o0aVar) {
                    if (o0aVar != null && !ei0Var.m()) {
                        fz6 fz6Var2 = fz6Var.m;
                        if (fz6Var.g.f && fz6Var2 != null && fz6Var2.e && ((ei0Var instanceof fub) || (ei0Var instanceof pl7) || ei0Var.y >= fz6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    fz6Var = fz6Var.m;
                    if (fz6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(fz6Var.c[i], ei0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        ei0 ei0Var = this.a;
        if (k(ei0Var)) {
            z = ei0Var.n();
        } else {
            z = true;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 != null && ei0Var2.n != 0) {
            return z & ei0Var2.n();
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

    public final boolean h(fz6 fz6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(fz6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(fz6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(fz6 fz6Var) {
        if (d(fz6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            ei0 ei0Var = this.c;
            ei0Var.getClass();
            if (ei0Var.n != 0) {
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
                ei0 ei0Var = this.a;
                if (ei0Var.n != 0) {
                    z2 = false;
                }
                g5f.p(z2);
                ei0Var.c.b();
                ei0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            ei0 ei0Var2 = this.c;
            ei0Var2.getClass();
            if (ei0Var2.n != 0) {
                z2 = false;
            }
            g5f.p(z2);
            ei0Var2.c.b();
            ei0Var2.v();
            this.f = false;
        }
    }

    public final int m(ei0 ei0Var, fz6 fz6Var, jac jacVar, ne3 ne3Var) {
        ei0 ei0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        o0a[] o0aVarArr = fz6Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        o0a o0aVar = ei0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (o0aVar != o0aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = jacVar.q(i2);
        if (!q || objArr != null) {
            if (!ei0Var.E) {
                m94 m94Var = ((m94[]) jacVar.d)[i2];
                if (m94Var != null) {
                    i = m94Var.length();
                } else {
                    i = 0;
                }
                sr4[] sr4VarArr = new sr4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    m94Var.getClass();
                    sr4VarArr[i3] = m94Var.i(i3);
                }
                o0a o0aVar2 = o0aVarArr[i2];
                o0aVar2.getClass();
                ei0Var.C(sr4VarArr, o0aVar2, fz6Var.e(), fz6Var.p, fz6Var.g.a);
                return 3;
            } else if (!ei0Var.n()) {
                return 0;
            } else {
                a(ei0Var, ne3Var);
                if (!q || g()) {
                    if (ei0Var == ei0Var2) {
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
        ei0 ei0Var = this.c;
        if (ei0Var == null || ei0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ei0 ei0Var = this.a;
        byte b2 = ei0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            g5f.p(z);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 != null && (b = ei0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            g5f.p(z);
            ei0Var2.n = (byte) 2;
            ei0Var2.w();
        }
    }
}
