package defpackage;
public abstract class dd6 {
    public final ow7 a;
    public boolean b;
    public int c = -1;
    public final hn7 d;

    public dd6(hn7 hn7Var, ow7 ow7Var) {
        this.d = hn7Var;
        this.a = ow7Var;
    }

    public final void a(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        if (z != this.b) {
            this.b = z;
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            hn7 hn7Var = this.d;
            int i2 = hn7Var.c;
            hn7Var.c = i + i2;
            if (!hn7Var.d) {
                hn7Var.d = true;
                while (true) {
                    try {
                        int i3 = hn7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        if (i2 == 0 && i3 > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 > 0 && i3 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                            hn7Var.e();
                        } else if (z3) {
                            hn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        hn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                hn7Var.c(this);
            }
        }
    }

    public boolean d(w66 w66Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
