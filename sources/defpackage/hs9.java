package defpackage;

import j$.util.Objects;
public final class hs9 {
    public final qj0 a;
    public final int b;
    public final qj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public hs9(qj0 qj0Var, qj0 qj0Var2, int i) {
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
            alf.q(z);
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
        if (qj0Var instanceof h6c) {
            h6c h6cVar = (h6c) qj0Var;
            alf.q(h6cVar.H);
            h6cVar.f0 = j;
        }
    }

    public final void a(qj0 qj0Var, zh3 zh3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != qj0Var && this.c != qj0Var) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        if (!k(qj0Var)) {
            return;
        }
        if (qj0Var == ((qj0) zh3Var.e)) {
            zh3Var.f = null;
            zh3Var.e = null;
            zh3Var.a = true;
        }
        b(qj0Var);
        if (qj0Var.n != 1) {
            z2 = false;
        }
        alf.q(z2);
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

    public final qj0 d(k77 k77Var) {
        cba cbaVar;
        if (k77Var != null && (cbaVar = k77Var.c[this.b]) != null) {
            qj0 qj0Var = this.a;
            if (qj0Var.r == cbaVar) {
                return qj0Var;
            }
            qj0 qj0Var2 = this.c;
            if (qj0Var2 != null && qj0Var2.r == cbaVar) {
                return qj0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(k77 k77Var, qj0 qj0Var) {
        if (qj0Var != null) {
            cba[] cbaVarArr = k77Var.c;
            int i = this.b;
            cba cbaVar = cbaVarArr[i];
            cba cbaVar2 = qj0Var.r;
            if (cbaVar2 != null) {
                if (cbaVar2 == cbaVar) {
                    if (cbaVar != null && !qj0Var.k()) {
                        k77 k77Var2 = k77Var.m;
                        if (k77Var.g.f && k77Var2 != null && k77Var2.e && ((qj0Var instanceof h6c) || (qj0Var instanceof vt7) || qj0Var.y >= k77Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    k77Var = k77Var.m;
                    if (k77Var == null) {
                        return false;
                    }
                } while (!Objects.equals(k77Var.c[i], qj0Var.r));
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

    public final boolean h(k77 k77Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(k77Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(k77Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(k77 k77Var) {
        if (d(k77Var) != null) {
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
                alf.q(z2);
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
            alf.q(z2);
            qj0Var2.c.k();
            qj0Var2.v();
            this.f = false;
        }
    }

    public final int m(qj0 qj0Var, k77 k77Var, dy6 dy6Var, zh3 zh3Var) {
        qj0 qj0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        cba[] cbaVarArr = k77Var.c;
        if (qj0Var == null || qj0Var.n == 0 || (qj0Var == (qj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (qj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        cba cbaVar = qj0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (cbaVar != cbaVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean r = dy6Var.r(i2);
        if (!r || objArr != null) {
            if (!qj0Var.H) {
                ne4 ne4Var = ((ne4[]) dy6Var.d)[i2];
                if (ne4Var != null) {
                    i = ne4Var.length();
                } else {
                    i = 0;
                }
                ix4[] ix4VarArr = new ix4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    ne4Var.getClass();
                    ix4VarArr[i3] = ne4Var.i(i3);
                }
                cba cbaVar2 = cbaVarArr[i2];
                cbaVar2.getClass();
                qj0Var.C(ix4VarArr, cbaVar2, k77Var.e(), k77Var.p, k77Var.g.a);
                return 3;
            } else if (!qj0Var.l()) {
                return 0;
            } else {
                a(qj0Var, zh3Var);
                if (!r || g()) {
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
            alf.q(z);
            qj0Var.n = (byte) 2;
            qj0Var.w();
            return;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 != null && (b = qj0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            alf.q(z);
            qj0Var2.n = (byte) 2;
            qj0Var2.w();
        }
    }
}
