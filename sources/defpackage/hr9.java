package defpackage;

import j$.util.Objects;
public final class hr9 {
    public final qj0 a;
    public final int b;
    public final qj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public hr9(qj0 qj0Var, qj0 qj0Var2, int i) {
        this.a = qj0Var;
        this.b = i;
        this.c = qj0Var2;
    }

    public static void b(qj0 qj0Var) {
        boolean z;
        byte b = qj0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            qj0Var.n = (byte) 1;
            qj0Var.x();
        }
    }

    public static boolean k(qj0 qj0Var) {
        if (qj0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(qj0 qj0Var, long j) {
        qj0Var.H = true;
        if (qj0Var instanceof a5c) {
            a5c a5cVar = (a5c) qj0Var;
            tjf.q(a5cVar.H);
            a5cVar.f0 = j;
        }
    }

    public final void a(qj0 qj0Var, xh3 xh3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != qj0Var && this.c != qj0Var) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        if (!k(qj0Var)) {
            return;
        }
        if (qj0Var == ((qj0) xh3Var.e)) {
            xh3Var.f = null;
            xh3Var.e = null;
            xh3Var.a = true;
        }
        b(qj0Var);
        if (qj0Var.n != 1) {
            z2 = false;
        }
        tjf.q(z2);
        qj0Var.c.k();
        qj0Var.n = (byte) 0;
        qj0Var.r = null;
        qj0Var.s = null;
        qj0Var.H = false;
        qj0Var.o();
        qj0Var.K = null;
        qj0Var.L = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        qj0 qj0Var = this.c;
        if (qj0Var != null && k(qj0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final qj0 d(v67 v67Var) {
        caa caaVar;
        if (v67Var != null && (caaVar = v67Var.c[this.b]) != null) {
            qj0 qj0Var = this.a;
            if (qj0Var.r == caaVar) {
                return qj0Var;
            }
            qj0 qj0Var2 = this.c;
            if (qj0Var2 != null && qj0Var2.r == caaVar) {
                return qj0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(v67 v67Var, qj0 qj0Var) {
        if (qj0Var != null) {
            caa[] caaVarArr = v67Var.c;
            int i = this.b;
            caa caaVar = caaVarArr[i];
            caa caaVar2 = qj0Var.r;
            if (caaVar2 != null) {
                if (caaVar2 == caaVar) {
                    if (caaVar != null && !qj0Var.k()) {
                        v67 v67Var2 = v67Var.m;
                        if (v67Var.g.f && v67Var2 != null && v67Var2.e && ((qj0Var instanceof a5c) || (qj0Var instanceof ht7) || qj0Var.y >= v67Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    v67Var = v67Var.m;
                    if (v67Var == null) {
                        return false;
                    }
                } while (!Objects.equals(v67Var.c[i], qj0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        qj0 qj0Var = this.a;
        if (k(qj0Var)) {
            z = qj0Var.l();
        } else {
            z = true;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 != null && qj0Var2.n != 0) {
            return z & qj0Var2.l();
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

    public final boolean h(v67 v67Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(v67Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(v67Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(v67 v67Var) {
        if (d(v67Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            qj0 qj0Var = this.c;
            qj0Var.getClass();
            if (qj0Var.n != 0) {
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
                qj0 qj0Var = this.a;
                if (qj0Var.n != 0) {
                    z2 = false;
                }
                tjf.q(z2);
                qj0Var.c.k();
                qj0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            qj0 qj0Var2 = this.c;
            qj0Var2.getClass();
            if (qj0Var2.n != 0) {
                z2 = false;
            }
            tjf.q(z2);
            qj0Var2.c.k();
            qj0Var2.v();
            this.f = false;
        }
    }

    public final int m(qj0 qj0Var, v67 v67Var, rlc rlcVar, xh3 xh3Var) {
        qj0 qj0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        caa[] caaVarArr = v67Var.c;
        if (qj0Var == null || qj0Var.n == 0 || (qj0Var == (qj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (qj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        caa caaVar = qj0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (caaVar != caaVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = rlcVar.q(i2);
        if (!q || objArr != null) {
            if (!qj0Var.H) {
                le4 le4Var = ((le4[]) rlcVar.d)[i2];
                if (le4Var != null) {
                    i = le4Var.length();
                } else {
                    i = 0;
                }
                gx4[] gx4VarArr = new gx4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    le4Var.getClass();
                    gx4VarArr[i3] = le4Var.i(i3);
                }
                caa caaVar2 = caaVarArr[i2];
                caaVar2.getClass();
                qj0Var.C(gx4VarArr, caaVar2, v67Var.e(), v67Var.p, v67Var.g.a);
                return 3;
            } else if (!qj0Var.l()) {
                return 0;
            } else {
                a(qj0Var, xh3Var);
                if (!q || g()) {
                    if (qj0Var == qj0Var2) {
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
        qj0 qj0Var = this.c;
        if (qj0Var == null || qj0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        qj0 qj0Var = this.a;
        byte b2 = qj0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            tjf.q(z);
            qj0Var.n = (byte) 2;
            qj0Var.w();
            return;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 != null && (b = qj0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            tjf.q(z);
            qj0Var2.n = (byte) 2;
            qj0Var2.w();
        }
    }
}
