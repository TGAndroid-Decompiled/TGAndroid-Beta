package defpackage;
public abstract class mf6 {
    public final iy7 a;
    public boolean b;
    public int c = -1;
    public final dp7 d;

    public mf6(dp7 dp7Var, iy7 iy7Var) {
        this.d = dp7Var;
        this.a = iy7Var;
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
            dp7 dp7Var = this.d;
            int i2 = dp7Var.c;
            dp7Var.c = i + i2;
            if (!dp7Var.d) {
                dp7Var.d = true;
                while (true) {
                    try {
                        int i3 = dp7Var.c;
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
                            dp7Var.e();
                        } else if (z3) {
                            dp7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        dp7Var.d = false;
                    }
                }
            }
            if (this.b) {
                dp7Var.c(this);
            }
        }
    }

    public boolean d(z86 z86Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
