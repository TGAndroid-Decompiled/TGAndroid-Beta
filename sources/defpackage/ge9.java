package defpackage;

import j$.util.Objects;
public final class ge9 {
    public final vg0 a;
    public final int b;
    public final vg0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ge9(vg0 vg0Var, vg0 vg0Var2, int i) {
        this.a = vg0Var;
        this.b = i;
        this.c = vg0Var2;
    }

    public static void b(vg0 vg0Var) {
        boolean z;
        byte b = vg0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            vg0Var.n = (byte) 1;
            vg0Var.x();
        }
    }

    public static boolean k(vg0 vg0Var) {
        if (vg0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(vg0 vg0Var, long j) {
        vg0Var.E = true;
        if (vg0Var instanceof tpb) {
            tpb tpbVar = (tpb) vg0Var;
            u0f.p(tpbVar.E);
            tpbVar.c0 = j;
        }
    }

    public final void a(vg0 vg0Var, rc3 rc3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != vg0Var && this.c != vg0Var) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        if (!k(vg0Var)) {
            return;
        }
        if (vg0Var == ((vg0) rc3Var.e)) {
            rc3Var.f = null;
            rc3Var.e = null;
            rc3Var.a = true;
        }
        b(vg0Var);
        if (vg0Var.n != 1) {
            z2 = false;
        }
        u0f.p(z2);
        vg0Var.c.s();
        vg0Var.n = (byte) 0;
        vg0Var.r = null;
        vg0Var.s = null;
        vg0Var.E = false;
        vg0Var.q();
        vg0Var.H = null;
        vg0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        vg0 vg0Var = this.c;
        if (vg0Var != null && k(vg0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final vg0 d(fw6 fw6Var) {
        rw9 rw9Var;
        if (fw6Var != null && (rw9Var = fw6Var.c[this.b]) != null) {
            vg0 vg0Var = this.a;
            if (vg0Var.r == rw9Var) {
                return vg0Var;
            }
            vg0 vg0Var2 = this.c;
            if (vg0Var2 != null && vg0Var2.r == rw9Var) {
                return vg0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(fw6 fw6Var, vg0 vg0Var) {
        if (vg0Var != null) {
            rw9[] rw9VarArr = fw6Var.c;
            int i = this.b;
            rw9 rw9Var = rw9VarArr[i];
            rw9 rw9Var2 = vg0Var.r;
            if (rw9Var2 != null) {
                if (rw9Var2 == rw9Var) {
                    if (rw9Var != null && !vg0Var.m()) {
                        fw6 fw6Var2 = fw6Var.m;
                        if (fw6Var.g.f && fw6Var2 != null && fw6Var2.e && ((vg0Var instanceof tpb) || (vg0Var instanceof ki7) || vg0Var.y >= fw6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    fw6Var = fw6Var.m;
                    if (fw6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(fw6Var.c[i], vg0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        vg0 vg0Var = this.a;
        if (k(vg0Var)) {
            z = vg0Var.n();
        } else {
            z = true;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 != null && vg0Var2.n != 0) {
            return z & vg0Var2.n();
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

    public final boolean h(fw6 fw6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(fw6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(fw6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(fw6 fw6Var) {
        if (d(fw6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            vg0 vg0Var = this.c;
            vg0Var.getClass();
            if (vg0Var.n != 0) {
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
                vg0 vg0Var = this.a;
                if (vg0Var.n != 0) {
                    z2 = false;
                }
                u0f.p(z2);
                vg0Var.c.s();
                vg0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            vg0 vg0Var2 = this.c;
            vg0Var2.getClass();
            if (vg0Var2.n != 0) {
                z2 = false;
            }
            u0f.p(z2);
            vg0Var2.c.s();
            vg0Var2.v();
            this.f = false;
        }
    }

    public final int m(vg0 vg0Var, fw6 fw6Var, b6c b6cVar, rc3 rc3Var) {
        vg0 vg0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        rw9[] rw9VarArr = fw6Var.c;
        if (vg0Var == null || vg0Var.n == 0 || (vg0Var == (vg0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (vg0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        rw9 rw9Var = vg0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (rw9Var != rw9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = b6cVar.q(i2);
        if (!q || objArr != null) {
            if (!vg0Var.E) {
                p74 p74Var = ((p74[]) b6cVar.d)[i2];
                if (p74Var != null) {
                    i = p74Var.length();
                } else {
                    i = 0;
                }
                np4[] np4VarArr = new np4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    p74Var.getClass();
                    np4VarArr[i3] = p74Var.i(i3);
                }
                rw9 rw9Var2 = rw9VarArr[i2];
                rw9Var2.getClass();
                vg0Var.C(np4VarArr, rw9Var2, fw6Var.e(), fw6Var.p, fw6Var.g.a);
                return 3;
            } else if (!vg0Var.n()) {
                return 0;
            } else {
                a(vg0Var, rc3Var);
                if (!q || g()) {
                    if (vg0Var == vg0Var2) {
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
        vg0 vg0Var = this.c;
        if (vg0Var == null || vg0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        vg0 vg0Var = this.a;
        byte b2 = vg0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            u0f.p(z);
            vg0Var.n = (byte) 2;
            vg0Var.w();
            return;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 != null && (b = vg0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            u0f.p(z);
            vg0Var2.n = (byte) 2;
            vg0Var2.w();
        }
    }
}
