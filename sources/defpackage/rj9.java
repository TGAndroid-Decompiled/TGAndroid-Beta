package defpackage;

import j$.util.Objects;
public final class rj9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public rj9(ei0 ei0Var, ei0 ei0Var2, int i) {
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
            m7f.p(z);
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
        if (ei0Var instanceof cwb) {
            cwb cwbVar = (cwb) ei0Var;
            m7f.p(cwbVar.E);
            cwbVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, bf3 bf3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != ei0Var && this.c != ei0Var) {
            z = false;
        } else {
            z = true;
        }
        m7f.p(z);
        if (!k(ei0Var)) {
            return;
        }
        if (ei0Var == ((ei0) bf3Var.e)) {
            bf3Var.f = null;
            bf3Var.e = null;
            bf3Var.a = true;
        }
        b(ei0Var);
        if (ei0Var.n != 1) {
            z2 = false;
        }
        m7f.p(z2);
        ei0Var.c.h();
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

    public final ei0 d(e07 e07Var) {
        y1a y1aVar;
        if (e07Var != null && (y1aVar = e07Var.c[this.b]) != null) {
            ei0 ei0Var = this.a;
            if (ei0Var.r == y1aVar) {
                return ei0Var;
            }
            ei0 ei0Var2 = this.c;
            if (ei0Var2 != null && ei0Var2.r == y1aVar) {
                return ei0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(e07 e07Var, ei0 ei0Var) {
        if (ei0Var != null) {
            y1a[] y1aVarArr = e07Var.c;
            int i = this.b;
            y1a y1aVar = y1aVarArr[i];
            y1a y1aVar2 = ei0Var.r;
            if (y1aVar2 != null) {
                if (y1aVar2 == y1aVar) {
                    if (y1aVar != null && !ei0Var.m()) {
                        e07 e07Var2 = e07Var.m;
                        if (e07Var.g.f && e07Var2 != null && e07Var2.e && ((ei0Var instanceof cwb) || (ei0Var instanceof qm7) || ei0Var.y >= e07Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    e07Var = e07Var.m;
                    if (e07Var == null) {
                        return false;
                    }
                } while (!Objects.equals(e07Var.c[i], ei0Var.r));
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

    public final boolean h(e07 e07Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(e07Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(e07Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(e07 e07Var) {
        if (d(e07Var) != null) {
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
                m7f.p(z2);
                ei0Var.c.h();
                ei0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            ei0 ei0Var2 = this.c;
            ei0Var2.getClass();
            if (ei0Var2.n != 0) {
                z2 = false;
            }
            m7f.p(z2);
            ei0Var2.c.h();
            ei0Var2.v();
            this.f = false;
        }
    }

    public final int m(ei0 ei0Var, e07 e07Var, lcc lccVar, bf3 bf3Var) {
        ei0 ei0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        y1a[] y1aVarArr = e07Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        y1a y1aVar = ei0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (y1aVar != y1aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean q = lccVar.q(i2);
        if (!q || objArr != null) {
            if (!ei0Var.E) {
                da4 da4Var = ((da4[]) lccVar.d)[i2];
                if (da4Var != null) {
                    i = da4Var.length();
                } else {
                    i = 0;
                }
                is4[] is4VarArr = new is4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    da4Var.getClass();
                    is4VarArr[i3] = da4Var.i(i3);
                }
                y1a y1aVar2 = y1aVarArr[i2];
                y1aVar2.getClass();
                ei0Var.C(is4VarArr, y1aVar2, e07Var.e(), e07Var.p, e07Var.g.a);
                return 3;
            } else if (!ei0Var.n()) {
                return 0;
            } else {
                a(ei0Var, bf3Var);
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
            m7f.p(z);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 != null && (b = ei0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            m7f.p(z);
            ei0Var2.n = (byte) 2;
            ei0Var2.w();
        }
    }
}
