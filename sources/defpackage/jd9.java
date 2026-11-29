package defpackage;

import j$.util.Objects;
public final class jd9 {
    public final vh0 a;
    public final int b;
    public final vh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public jd9(vh0 vh0Var, vh0 vh0Var2, int i) {
        this.a = vh0Var;
        this.b = i;
        this.c = vh0Var2;
    }

    public static void b(vh0 vh0Var) {
        boolean z;
        byte b = vh0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            vh0Var.n = (byte) 1;
            vh0Var.x();
        }
    }

    public static boolean k(vh0 vh0Var) {
        if (vh0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(vh0 vh0Var, long j) {
        vh0Var.E = true;
        if (vh0Var instanceof xob) {
            xob xobVar = (xob) vh0Var;
            kze.p(xobVar.E);
            xobVar.c0 = j;
        }
    }

    public final void a(vh0 vh0Var, nd3 nd3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != vh0Var && this.c != vh0Var) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        if (!k(vh0Var)) {
            return;
        }
        if (vh0Var == ((vh0) nd3Var.e)) {
            nd3Var.f = null;
            nd3Var.e = null;
            nd3Var.a = true;
        }
        b(vh0Var);
        if (vh0Var.n != 1) {
            z2 = false;
        }
        kze.p(z2);
        vh0Var.c.h();
        vh0Var.n = (byte) 0;
        vh0Var.r = null;
        vh0Var.s = null;
        vh0Var.E = false;
        vh0Var.q();
        vh0Var.H = null;
        vh0Var.I = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        vh0 vh0Var = this.c;
        if (vh0Var != null && k(vh0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final vh0 d(wv6 wv6Var) {
        tv9 tv9Var;
        if (wv6Var != null && (tv9Var = wv6Var.c[this.b]) != null) {
            vh0 vh0Var = this.a;
            if (vh0Var.r == tv9Var) {
                return vh0Var;
            }
            vh0 vh0Var2 = this.c;
            if (vh0Var2 != null && vh0Var2.r == tv9Var) {
                return vh0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(wv6 wv6Var, vh0 vh0Var) {
        if (vh0Var != null) {
            tv9[] tv9VarArr = wv6Var.c;
            int i = this.b;
            tv9 tv9Var = tv9VarArr[i];
            tv9 tv9Var2 = vh0Var.r;
            if (tv9Var2 != null) {
                if (tv9Var2 == tv9Var) {
                    if (tv9Var != null && !vh0Var.m()) {
                        wv6 wv6Var2 = wv6Var.m;
                        if (wv6Var.g.f && wv6Var2 != null && wv6Var2.e && ((vh0Var instanceof xob) || (vh0Var instanceof di7) || vh0Var.y >= wv6Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    wv6Var = wv6Var.m;
                    if (wv6Var == null) {
                        return false;
                    }
                } while (!Objects.equals(wv6Var.c[i], vh0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        vh0 vh0Var = this.a;
        if (k(vh0Var)) {
            z = vh0Var.n();
        } else {
            z = true;
        }
        vh0 vh0Var2 = this.c;
        if (vh0Var2 != null && vh0Var2.n != 0) {
            return z & vh0Var2.n();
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

    public final boolean h(wv6 wv6Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(wv6Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(wv6Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(wv6 wv6Var) {
        if (d(wv6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            vh0 vh0Var = this.c;
            vh0Var.getClass();
            if (vh0Var.n != 0) {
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
                vh0 vh0Var = this.a;
                if (vh0Var.n != 0) {
                    z2 = false;
                }
                kze.p(z2);
                vh0Var.c.h();
                vh0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            vh0 vh0Var2 = this.c;
            vh0Var2.getClass();
            if (vh0Var2.n != 0) {
                z2 = false;
            }
            kze.p(z2);
            vh0Var2.c.h();
            vh0Var2.v();
            this.f = false;
        }
    }

    public final int m(vh0 vh0Var, wv6 wv6Var, e5c e5cVar, nd3 nd3Var) {
        vh0 vh0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        tv9[] tv9VarArr = wv6Var.c;
        if (vh0Var == null || vh0Var.n == 0 || (vh0Var == (vh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (vh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        tv9 tv9Var = vh0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (tv9Var != tv9VarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = e5cVar.q(i2);
        if (!q || objArr != null) {
            if (!vh0Var.E) {
                h84 h84Var = ((h84[]) e5cVar.d)[i2];
                if (h84Var != null) {
                    i = h84Var.length();
                } else {
                    i = 0;
                }
                np4[] np4VarArr = new np4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    h84Var.getClass();
                    np4VarArr[i3] = h84Var.i(i3);
                }
                tv9 tv9Var2 = tv9VarArr[i2];
                tv9Var2.getClass();
                vh0Var.C(np4VarArr, tv9Var2, wv6Var.e(), wv6Var.p, wv6Var.g.a);
                return 3;
            } else if (!vh0Var.n()) {
                return 0;
            } else {
                a(vh0Var, nd3Var);
                if (!q || g()) {
                    if (vh0Var == vh0Var2) {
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
        vh0 vh0Var = this.c;
        if (vh0Var == null || vh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        vh0 vh0Var = this.a;
        byte b2 = vh0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            kze.p(z);
            vh0Var.n = (byte) 2;
            vh0Var.w();
            return;
        }
        vh0 vh0Var2 = this.c;
        if (vh0Var2 != null && (b = vh0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            kze.p(z);
            vh0Var2.n = (byte) 2;
            vh0Var2.w();
        }
    }
}
