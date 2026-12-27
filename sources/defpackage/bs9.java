package defpackage;

import j$.util.Objects;
public final class bs9 {
    public final nj0 a;
    public final int b;
    public final nj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public bs9(nj0 nj0Var, nj0 nj0Var2, int i) {
        this.a = nj0Var;
        this.b = i;
        this.c = nj0Var2;
    }

    public static void b(nj0 nj0Var) {
        boolean z;
        byte b = nj0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            nj0Var.n = (byte) 1;
            nj0Var.x();
        }
    }

    public static boolean k(nj0 nj0Var) {
        if (nj0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(nj0 nj0Var, long j) {
        nj0Var.H = true;
        if (nj0Var instanceof lpd) {
            lpd lpdVar = (lpd) nj0Var;
            i4h.q(lpdVar.H);
            lpdVar.f0 = j;
        }
    }

    public final void a(nj0 nj0Var, rh3 rh3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != nj0Var && this.c != nj0Var) {
            z = false;
        } else {
            z = true;
        }
        i4h.q(z);
        if (!k(nj0Var)) {
            return;
        }
        if (nj0Var == ((nj0) rh3Var.e)) {
            rh3Var.f = null;
            rh3Var.e = null;
            rh3Var.a = true;
        }
        b(nj0Var);
        if (nj0Var.n != 1) {
            z2 = false;
        }
        i4h.q(z2);
        nj0Var.c.k();
        nj0Var.n = (byte) 0;
        nj0Var.r = null;
        nj0Var.s = null;
        nj0Var.H = false;
        nj0Var.p();
        nj0Var.K = null;
        nj0Var.L = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        nj0 nj0Var = this.c;
        if (nj0Var != null && k(nj0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final nj0 d(d77 d77Var) {
        uaa uaaVar;
        if (d77Var != null && (uaaVar = d77Var.c[this.b]) != null) {
            nj0 nj0Var = this.a;
            if (nj0Var.r == uaaVar) {
                return nj0Var;
            }
            nj0 nj0Var2 = this.c;
            if (nj0Var2 != null && nj0Var2.r == uaaVar) {
                return nj0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(d77 d77Var, nj0 nj0Var) {
        if (nj0Var != null) {
            uaa[] uaaVarArr = d77Var.c;
            int i = this.b;
            uaa uaaVar = uaaVarArr[i];
            uaa uaaVar2 = nj0Var.r;
            if (uaaVar2 != null) {
                if (uaaVar2 == uaaVar) {
                    if (uaaVar != null && !nj0Var.j()) {
                        d77 d77Var2 = d77Var.m;
                        if (d77Var.g.f && d77Var2 != null && d77Var2.e && ((nj0Var instanceof lpd) || (nj0Var instanceof rt7) || nj0Var.y >= d77Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    d77Var = d77Var.m;
                    if (d77Var == null) {
                        return false;
                    }
                } while (!Objects.equals(d77Var.c[i], nj0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        nj0 nj0Var = this.a;
        if (k(nj0Var)) {
            z = nj0Var.l();
        } else {
            z = true;
        }
        nj0 nj0Var2 = this.c;
        if (nj0Var2 != null && nj0Var2.n != 0) {
            return z & nj0Var2.l();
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

    public final boolean h(d77 d77Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(d77Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(d77Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(d77 d77Var) {
        if (d(d77Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            nj0 nj0Var = this.c;
            nj0Var.getClass();
            if (nj0Var.n != 0) {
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
                nj0 nj0Var = this.a;
                if (nj0Var.n != 0) {
                    z2 = false;
                }
                i4h.q(z2);
                nj0Var.c.k();
                nj0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            nj0 nj0Var2 = this.c;
            nj0Var2.getClass();
            if (nj0Var2.n != 0) {
                z2 = false;
            }
            i4h.q(z2);
            nj0Var2.c.k();
            nj0Var2.v();
            this.f = false;
        }
    }

    public final int m(nj0 nj0Var, d77 d77Var, wx6 wx6Var, rh3 rh3Var) {
        nj0 nj0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        uaa[] uaaVarArr = d77Var.c;
        if (nj0Var == null || nj0Var.n == 0 || (nj0Var == (nj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (nj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        uaa uaaVar = nj0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (uaaVar != uaaVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean r = wx6Var.r(i2);
        if (!r || objArr != null) {
            if (!nj0Var.H) {
                ge4 ge4Var = ((ge4[]) wx6Var.d)[i2];
                if (ge4Var != null) {
                    i = ge4Var.length();
                } else {
                    i = 0;
                }
                cx4[] cx4VarArr = new cx4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    ge4Var.getClass();
                    cx4VarArr[i3] = ge4Var.i(i3);
                }
                uaa uaaVar2 = uaaVarArr[i2];
                uaaVar2.getClass();
                nj0Var.C(cx4VarArr, uaaVar2, d77Var.e(), d77Var.p, d77Var.g.a);
                return 3;
            } else if (!nj0Var.l()) {
                return 0;
            } else {
                a(nj0Var, rh3Var);
                if (!r || g()) {
                    if (nj0Var == nj0Var2) {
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
        nj0 nj0Var = this.c;
        if (nj0Var == null || nj0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        nj0 nj0Var = this.a;
        byte b2 = nj0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            i4h.q(z);
            nj0Var.n = (byte) 2;
            nj0Var.w();
            return;
        }
        nj0 nj0Var2 = this.c;
        if (nj0Var2 != null && (b = nj0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            i4h.q(z);
            nj0Var2.n = (byte) 2;
            nj0Var2.w();
        }
    }
}
