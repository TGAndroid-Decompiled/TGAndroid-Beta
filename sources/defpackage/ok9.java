package defpackage;

import j$.util.Objects;
public final class ok9 {
    public final ui0 a;
    public final int b;
    public final ui0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ok9(ui0 ui0Var, ui0 ui0Var2, int i) {
        this.a = ui0Var;
        this.b = i;
        this.c = ui0Var2;
    }

    public static void b(ui0 ui0Var) {
        boolean z;
        byte b = ui0Var.n;
        if (b == 2) {
            if (b == 2) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            ui0Var.n = (byte) 1;
            ui0Var.x();
        }
    }

    public static boolean k(ui0 ui0Var) {
        if (ui0Var.n != 0) {
            return true;
        }
        return false;
    }

    public static void o(ui0 ui0Var, long j) {
        ui0Var.H = true;
        if (ui0Var instanceof tje) {
            tje tjeVar = (tje) ui0Var;
            wyh.q(tjeVar.H);
            tjeVar.f0 = j;
        }
    }

    public final void a(ui0 ui0Var, xe3 xe3Var) {
        boolean z;
        boolean z2 = true;
        if (this.a != ui0Var && this.c != ui0Var) {
            z = false;
        } else {
            z = true;
        }
        wyh.q(z);
        if (!k(ui0Var)) {
            return;
        }
        if (ui0Var == ((ui0) xe3Var.e)) {
            xe3Var.f = null;
            xe3Var.e = null;
            xe3Var.a = true;
        }
        b(ui0Var);
        if (ui0Var.n != 1) {
            z2 = false;
        }
        wyh.q(z2);
        ui0Var.c.b();
        ui0Var.n = (byte) 0;
        ui0Var.r = null;
        ui0Var.s = null;
        ui0Var.H = false;
        ui0Var.p();
        ui0Var.K = null;
        ui0Var.L = -9223372036854775807L;
    }

    public final int c() {
        int i;
        boolean k = k(this.a);
        ui0 ui0Var = this.c;
        if (ui0Var != null && k(ui0Var)) {
            i = 1;
        } else {
            i = 0;
        }
        return (k ? 1 : 0) + i;
    }

    public final ui0 d(n17 n17Var) {
        y2a y2aVar;
        if (n17Var != null && (y2aVar = n17Var.c[this.b]) != null) {
            ui0 ui0Var = this.a;
            if (ui0Var.r == y2aVar) {
                return ui0Var;
            }
            ui0 ui0Var2 = this.c;
            if (ui0Var2 != null && ui0Var2.r == y2aVar) {
                return ui0Var2;
            }
            return null;
        }
        return null;
    }

    public final boolean e(n17 n17Var, ui0 ui0Var) {
        if (ui0Var != null) {
            y2a[] y2aVarArr = n17Var.c;
            int i = this.b;
            y2a y2aVar = y2aVarArr[i];
            y2a y2aVar2 = ui0Var.r;
            if (y2aVar2 != null) {
                if (y2aVar2 == y2aVar) {
                    if (y2aVar != null && !ui0Var.k()) {
                        n17 n17Var2 = n17Var.m;
                        if (n17Var.g.f && n17Var2 != null && n17Var2.e && ((ui0Var instanceof tje) || (ui0Var instanceof tn7) || ui0Var.y >= n17Var2.e())) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                do {
                    n17Var = n17Var.m;
                    if (n17Var == null) {
                        return false;
                    }
                } while (!Objects.equals(n17Var.c[i], ui0Var.r));
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        boolean z;
        ui0 ui0Var = this.a;
        if (k(ui0Var)) {
            z = ui0Var.l();
        } else {
            z = true;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 != null && ui0Var2.n != 0) {
            return z & ui0Var2.l();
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

    public final boolean h(n17 n17Var) {
        boolean z;
        boolean z2;
        byte b = this.d;
        if ((b == 2 || b == 5) && d(n17Var) == this.a) {
            z = true;
        } else {
            z = false;
        }
        byte b2 = this.d;
        if ((b2 == 3 || b2 == 4) && d(n17Var) == this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean i(n17 n17Var) {
        if (d(n17Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        byte b = this.d;
        if (b != 0 && b != 2 && b != 5) {
            ui0 ui0Var = this.c;
            ui0Var.getClass();
            if (ui0Var.n != 0) {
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
                ui0 ui0Var = this.a;
                if (ui0Var.n != 0) {
                    z2 = false;
                }
                wyh.q(z2);
                ui0Var.c.b();
                ui0Var.v();
                this.e = false;
            }
        } else if (this.f) {
            ui0 ui0Var2 = this.c;
            ui0Var2.getClass();
            if (ui0Var2.n != 0) {
                z2 = false;
            }
            wyh.q(z2);
            ui0Var2.c.b();
            ui0Var2.v();
            this.f = false;
        }
    }

    public final int m(ui0 ui0Var, n17 n17Var, fs6 fs6Var, xe3 xe3Var) {
        ui0 ui0Var2;
        Object[] objArr;
        int i;
        byte b;
        byte b2;
        y2a[] y2aVarArr = n17Var.c;
        if (ui0Var == null || ui0Var.n == 0 || (ui0Var == (ui0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ui0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        y2a y2aVar = ui0Var.r;
        int i2 = this.b;
        boolean z = false;
        if (y2aVar != y2aVarArr[i2]) {
            objArr = 1;
        } else {
            objArr = null;
        }
        boolean s = fs6Var.s(i2);
        if (!s || objArr != null) {
            if (!ui0Var.H) {
                sa4 sa4Var = ((sa4[]) fs6Var.d)[i2];
                if (sa4Var != null) {
                    i = sa4Var.length();
                } else {
                    i = 0;
                }
                et4[] et4VarArr = new et4[i];
                for (int i3 = 0; i3 < i; i3++) {
                    sa4Var.getClass();
                    et4VarArr[i3] = sa4Var.i(i3);
                }
                y2a y2aVar2 = y2aVarArr[i2];
                y2aVar2.getClass();
                ui0Var.C(et4VarArr, y2aVar2, n17Var.e(), n17Var.p, n17Var.g.a);
                return 3;
            } else if (!ui0Var.l()) {
                return 0;
            } else {
                a(ui0Var, xe3Var);
                if (!s || g()) {
                    if (ui0Var == ui0Var2) {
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
        ui0 ui0Var = this.c;
        if (ui0Var == null || ui0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ui0 ui0Var = this.a;
        byte b2 = ui0Var.n;
        boolean z = false;
        if (b2 == 1 && this.d != 5) {
            if (b2 == 1) {
                z = true;
            }
            wyh.q(z);
            ui0Var.n = (byte) 2;
            ui0Var.w();
            return;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 != null && (b = ui0Var2.n) == 1 && this.d != 4) {
            if (b == 1) {
                z = true;
            }
            wyh.q(z);
            ui0Var2.n = (byte) 2;
            ui0Var2.w();
        }
    }
}
