package defpackage;

import j$.util.Objects;
public final class bg9 {
    public final sh0 a;
    public final int b;
    public final sh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public bg9(sh0 sh0Var, sh0 sh0Var2, int i) {
        this.a = sh0Var;
        this.b = i;
        this.c = sh0Var2;
    }

    public static void b(sh0 sh0Var) {
        boolean z;
        byte b = sh0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            sh0Var.n = (byte) 1;
            sh0Var.x();
        }
    }

    public static boolean k(sh0 sh0Var) {
        if (sh0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(sh0 sh0Var, long j) {
        sh0Var.E = true;
        if (sh0Var instanceof urb) {
            urb urbVar = (urb) sh0Var;
            w2f.p(urbVar.E);
            urbVar.c0 = j;
        }
    }

    public final void a(sh0 sh0Var, ee3 ee3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != sh0Var && this.c != sh0Var) {
            z = false;
        } else {
            z = true;
        }
        w2f.p(z);
        if (!k(sh0Var)) {
            return;
        }
        if (sh0Var == ((sh0) ee3Var.e)) {
            ee3Var.f = null;
            ee3Var.e = null;
            ee3Var.a = true;
        }
        b(sh0Var);
        if (sh0Var.n != 1) {
            z2 = false;
        }
        w2f.p(z2);
        sh0Var.c.i();
        sh0Var.n = (byte) 0;
        sh0Var.r = null;
        sh0Var.s = null;
        sh0Var.E = false;
        sh0Var.q();
        sh0Var.H = null;
        sh0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        sh0 sh0Var = this.c;
        if (sh0Var != null && k(sh0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final sh0 d(vx6 vx6Var) {
        ky9 ky9Var;
        if (vx6Var != null && (ky9Var = vx6Var.c[this.b]) != null) {
            sh0 sh0Var = this.a;
            if (sh0Var.r == ky9Var) {
                return sh0Var;
            }
            sh0 sh0Var2 = this.c;
            if (sh0Var2 != null && sh0Var2.r == ky9Var) {
                return sh0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(vx6 vx6Var, sh0 sh0Var) {
        if (sh0Var != null) {
            ky9[] ky9VarArr = vx6Var.c;
            int i = this.b;
            ky9 ky9Var = ky9VarArr[i];
            ky9 ky9Var2 = sh0Var.r;
            if (ky9Var2 != null) {
                if (ky9Var2 == ky9Var) {
                    if (ky9Var != null && !sh0Var.m()) {
                        vx6 vx6Var2 = vx6Var.m;
                        if (vx6Var.g.f && vx6Var2 != null && vx6Var2.e && ((sh0Var instanceof urb) || (sh0Var instanceof fk7) || sh0Var.y >= vx6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    vx6Var = vx6Var.m;
                    if (vx6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(vx6Var.c[i], sh0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        sh0 sh0Var = this.a;
        if (k(sh0Var)) {
            z = sh0Var.n();
        } else {
            z = true;
        }
        sh0 sh0Var2 = this.c;
        if (sh0Var2 != null && sh0Var2.n != 0) {
            return z & sh0Var2.n();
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

    public final boolean h(vx6 vx6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(vx6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(vx6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(vx6 vx6Var) {
        if (d(vx6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            sh0 sh0Var = this.c;
            sh0Var.getClass();
            if (sh0Var.n != 0) {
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
                sh0 sh0Var = this.a;
                if (sh0Var.n != 0) {
                    z2 = false;
                }
                w2f.p(z2);
                sh0Var.c.i();
                sh0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            sh0 sh0Var2 = this.c;
            sh0Var2.getClass();
            if (sh0Var2.n != 0) {
                z2 = false;
            }
            w2f.p(z2);
            sh0Var2.c.i();
            sh0Var2.v();
            this.f = false;
        }
    }

    public final int m(sh0 sh0Var, vx6 vx6Var, b8c b8cVar, ee3 ee3Var) {
        sh0 sh0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        ky9[] ky9VarArr = vx6Var.c;
        if (sh0Var == null || sh0Var.n == 0 || (sh0Var == (sh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (sh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ky9 ky9Var = sh0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (ky9Var != ky9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = b8cVar.q(i2);
        if (!q || objArr != null) {
            if (!sh0Var.E) {
                f94 f94Var = ((f94[]) b8cVar.d)[i2];
                if (f94Var != null) {
                    i = f94Var.length();
                } else {
                    i = 0;
                }
                dr4[] dr4VarArr = new dr4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    f94Var.getClass();
                    dr4VarArr[i3] = f94Var.i(i3);
                }
                ky9 ky9Var2 = ky9VarArr[i2];
                ky9Var2.getClass();
                sh0Var.C(dr4VarArr, ky9Var2, vx6Var.e(), vx6Var.p, vx6Var.g.a);
                return 3;
            } else if (!sh0Var.n()) {
                return 0;
            } else {
                a(sh0Var, ee3Var);
                if (!q || g()) {
                    if (sh0Var == sh0Var2) {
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
        sh0 sh0Var = this.c;
        if (sh0Var == null || sh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        sh0 sh0Var = this.a;
        byte b2 = sh0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            w2f.p(z);
            sh0Var.n = (byte) 2;
            sh0Var.w();
            return;
        }
        sh0 sh0Var2 = this.c;
        if (sh0Var2 != null && (b = sh0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            w2f.p(z);
            sh0Var2.n = (byte) 2;
            sh0Var2.w();
        }
    }
}
