package defpackage;

import j$.util.Objects;
public final class rh9 {
    public final yh0 a;
    public final int b;
    public final yh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public rh9(yh0 yh0Var, yh0 yh0Var2, int i) {
        this.a = yh0Var;
        this.b = i;
        this.c = yh0Var2;
    }

    public static void b(yh0 yh0Var) {
        boolean z;
        byte b = yh0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            yh0Var.n = (byte) 1;
            yh0Var.x();
        }
    }

    public static boolean k(yh0 yh0Var) {
        if (yh0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(yh0 yh0Var, long j) {
        yh0Var.E = true;
        if (yh0Var instanceof otb) {
            otb otbVar = (otb) yh0Var;
            u4f.p(otbVar.E);
            otbVar.c0 = j;
        }
    }

    public final void a(yh0 yh0Var, ke3 ke3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != yh0Var && this.c != yh0Var) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        if (!k(yh0Var)) {
            return;
        }
        if (yh0Var == ((yh0) ke3Var.e)) {
            ke3Var.f = null;
            ke3Var.e = null;
            ke3Var.a = true;
        }
        b(yh0Var);
        if (yh0Var.n != 1) {
            z2 = false;
        }
        u4f.p(z2);
        yh0Var.c.b();
        yh0Var.n = (byte) 0;
        yh0Var.r = null;
        yh0Var.s = null;
        yh0Var.E = false;
        yh0Var.q();
        yh0Var.H = null;
        yh0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        yh0 yh0Var = this.c;
        if (yh0Var != null && k(yh0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final yh0 d(my6 my6Var) {
        c0a c0aVar;
        if (my6Var != null && (c0aVar = my6Var.c[this.b]) != null) {
            yh0 yh0Var = this.a;
            if (yh0Var.r == c0aVar) {
                return yh0Var;
            }
            yh0 yh0Var2 = this.c;
            if (yh0Var2 != null && yh0Var2.r == c0aVar) {
                return yh0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(my6 my6Var, yh0 yh0Var) {
        if (yh0Var != null) {
            c0a[] c0aVarArr = my6Var.c;
            int i = this.b;
            c0a c0aVar = c0aVarArr[i];
            c0a c0aVar2 = yh0Var.r;
            if (c0aVar2 != null) {
                if (c0aVar2 == c0aVar) {
                    if (c0aVar != null && !yh0Var.m()) {
                        my6 my6Var2 = my6Var.m;
                        if (my6Var.g.f && my6Var2 != null && my6Var2.e && ((yh0Var instanceof otb) || (yh0Var instanceof wk7) || yh0Var.y >= my6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    my6Var = my6Var.m;
                    if (my6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(my6Var.c[i], yh0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        yh0 yh0Var = this.a;
        if (k(yh0Var)) {
            z = yh0Var.n();
        } else {
            z = true;
        }
        yh0 yh0Var2 = this.c;
        if (yh0Var2 != null && yh0Var2.n != 0) {
            return z & yh0Var2.n();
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

    public final boolean h(my6 my6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(my6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(my6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(my6 my6Var) {
        if (d(my6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            yh0 yh0Var = this.c;
            yh0Var.getClass();
            if (yh0Var.n != 0) {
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
                yh0 yh0Var = this.a;
                if (yh0Var.n != 0) {
                    z2 = false;
                }
                u4f.p(z2);
                yh0Var.c.b();
                yh0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            yh0 yh0Var2 = this.c;
            yh0Var2.getClass();
            if (yh0Var2.n != 0) {
                z2 = false;
            }
            u4f.p(z2);
            yh0Var2.c.b();
            yh0Var2.v();
            this.f = false;
        }
    }

    public final int m(yh0 yh0Var, my6 my6Var, v9c v9cVar, ke3 ke3Var) {
        yh0 yh0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        c0a[] c0aVarArr = my6Var.c;
        if (yh0Var == null || yh0Var.n == 0 || (yh0Var == (yh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (yh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        c0a c0aVar = yh0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (c0aVar != c0aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = v9cVar.q(i2);
        if (!q || objArr != null) {
            if (!yh0Var.E) {
                j94 j94Var = ((j94[]) v9cVar.d)[i2];
                if (j94Var != null) {
                    i = j94Var.length();
                } else {
                    i = 0;
                }
                or4[] or4VarArr = new or4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    j94Var.getClass();
                    or4VarArr[i3] = j94Var.i(i3);
                }
                c0a c0aVar2 = c0aVarArr[i2];
                c0aVar2.getClass();
                yh0Var.C(or4VarArr, c0aVar2, my6Var.e(), my6Var.p, my6Var.g.a);
                return 3;
            } else if (!yh0Var.n()) {
                return 0;
            } else {
                a(yh0Var, ke3Var);
                if (!q || g()) {
                    if (yh0Var == yh0Var2) {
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
        yh0 yh0Var = this.c;
        if (yh0Var == null || yh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        yh0 yh0Var = this.a;
        byte b2 = yh0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            u4f.p(z);
            yh0Var.n = (byte) 2;
            yh0Var.w();
            return;
        }
        yh0 yh0Var2 = this.c;
        if (yh0Var2 != null && (b = yh0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            u4f.p(z);
            yh0Var2.n = (byte) 2;
            yh0Var2.w();
        }
    }
}
