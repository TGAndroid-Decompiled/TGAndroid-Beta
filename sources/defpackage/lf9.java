package defpackage;

import j$.util.Objects;
public final class lf9 {
    public final fh0 a;
    public final int b;
    public final fh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public lf9(fh0 fh0Var, fh0 fh0Var2, int i) {
        this.a = fh0Var;
        this.b = i;
        this.c = fh0Var2;
    }

    public static void b(fh0 fh0Var) {
        boolean z;
        byte b = fh0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            y1f.p(z);
            fh0Var.n = (byte) 1;
            fh0Var.x();
        }
    }

    public static boolean k(fh0 fh0Var) {
        if (fh0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(fh0 fh0Var, long j) {
        fh0Var.E = true;
        if (fh0Var instanceof brb) {
            brb brbVar = (brb) fh0Var;
            y1f.p(brbVar.E);
            brbVar.c0 = j;
        }
    }

    public final void a(fh0 fh0Var, ld3 ld3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != fh0Var && this.c != fh0Var) {
            z = false;
        } else {
            z = true;
        }
        y1f.p(z);
        if (!k(fh0Var)) {
            return;
        }
        if (fh0Var == ((fh0) ld3Var.e)) {
            ld3Var.f = null;
            ld3Var.e = null;
            ld3Var.a = true;
        }
        b(fh0Var);
        if (fh0Var.n != 1) {
            z2 = false;
        }
        y1f.p(z2);
        fh0Var.c.g();
        fh0Var.n = (byte) 0;
        fh0Var.r = null;
        fh0Var.s = null;
        fh0Var.E = false;
        fh0Var.q();
        fh0Var.H = null;
        fh0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        fh0 fh0Var = this.c;
        if (fh0Var != null && k(fh0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final fh0 d(cx6 cx6Var) {
        ux9 ux9Var;
        if (cx6Var != null && (ux9Var = cx6Var.c[this.b]) != null) {
            fh0 fh0Var = this.a;
            if (fh0Var.r == ux9Var) {
                return fh0Var;
            }
            fh0 fh0Var2 = this.c;
            if (fh0Var2 != null && fh0Var2.r == ux9Var) {
                return fh0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(cx6 cx6Var, fh0 fh0Var) {
        if (fh0Var != null) {
            ux9[] ux9VarArr = cx6Var.c;
            int i = this.b;
            ux9 ux9Var = ux9VarArr[i];
            ux9 ux9Var2 = fh0Var.r;
            if (ux9Var2 != null) {
                if (ux9Var2 == ux9Var) {
                    if (ux9Var != null && !fh0Var.m()) {
                        cx6 cx6Var2 = cx6Var.m;
                        if (cx6Var.g.f && cx6Var2 != null && cx6Var2.e && ((fh0Var instanceof brb) || (fh0Var instanceof lj7) || fh0Var.y >= cx6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    cx6Var = cx6Var.m;
                    if (cx6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(cx6Var.c[i], fh0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        fh0 fh0Var = this.a;
        if (k(fh0Var)) {
            z = fh0Var.n();
        } else {
            z = true;
        }
        fh0 fh0Var2 = this.c;
        if (fh0Var2 != null && fh0Var2.n != 0) {
            return z & fh0Var2.n();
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

    public final boolean h(cx6 cx6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(cx6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(cx6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(cx6 cx6Var) {
        if (d(cx6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            fh0 fh0Var = this.c;
            fh0Var.getClass();
            if (fh0Var.n != 0) {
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
                fh0 fh0Var = this.a;
                if (fh0Var.n != 0) {
                    z2 = false;
                }
                y1f.p(z2);
                fh0Var.c.g();
                fh0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            fh0 fh0Var2 = this.c;
            fh0Var2.getClass();
            if (fh0Var2.n != 0) {
                z2 = false;
            }
            y1f.p(z2);
            fh0Var2.c.g();
            fh0Var2.v();
            this.f = false;
        }
    }

    public final int m(fh0 fh0Var, cx6 cx6Var, i7c i7cVar, ld3 ld3Var) {
        fh0 fh0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        ux9[] ux9VarArr = cx6Var.c;
        if (fh0Var == null || fh0Var.n == 0 || (fh0Var == (fh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (fh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ux9 ux9Var = fh0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (ux9Var != ux9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = i7cVar.q(i2);
        if (!q || objArr != null) {
            if (!fh0Var.E) {
                k84 k84Var = ((k84[]) i7cVar.d)[i2];
                if (k84Var != null) {
                    i = k84Var.length();
                } else {
                    i = 0;
                }
                jq4[] jq4VarArr = new jq4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    k84Var.getClass();
                    jq4VarArr[i3] = k84Var.i(i3);
                }
                ux9 ux9Var2 = ux9VarArr[i2];
                ux9Var2.getClass();
                fh0Var.C(jq4VarArr, ux9Var2, cx6Var.e(), cx6Var.p, cx6Var.g.a);
                return 3;
            } else if (!fh0Var.n()) {
                return 0;
            } else {
                a(fh0Var, ld3Var);
                if (!q || g()) {
                    if (fh0Var == fh0Var2) {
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
        fh0 fh0Var = this.c;
        if (fh0Var == null || fh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        fh0 fh0Var = this.a;
        byte b2 = fh0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            y1f.p(z);
            fh0Var.n = (byte) 2;
            fh0Var.w();
            return;
        }
        fh0 fh0Var2 = this.c;
        if (fh0Var2 != null && (b = fh0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            y1f.p(z);
            fh0Var2.n = (byte) 2;
            fh0Var2.w();
        }
    }
}
