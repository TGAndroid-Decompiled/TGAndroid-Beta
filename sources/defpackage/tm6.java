package defpackage;
public abstract class tm6 {
    public final w68 a;
    public boolean b;
    public int c = -1;
    public final lx7 d;

    public tm6(lx7 lx7Var, w68 w68Var) {
        this.d = lx7Var;
        this.a = w68Var;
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
            lx7 lx7Var = this.d;
            int i2 = lx7Var.c;
            lx7Var.c = i + i2;
            if (!lx7Var.d) {
                lx7Var.d = true;
                while (true) {
                    try {
                        int i3 = lx7Var.c;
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
                            lx7Var.e();
                        } else if (z3) {
                            lx7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        lx7Var.d = false;
                    }
                }
            }
            if (this.b) {
                lx7Var.c(this);
            }
        }
    }

    public boolean d(fg6 fg6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
