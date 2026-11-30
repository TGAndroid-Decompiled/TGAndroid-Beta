package defpackage;
public abstract class ac6 {
    public final fu7 a;
    public boolean b;
    public int c = -1;
    public final cm7 d;

    public ac6(cm7 cm7Var, fu7 fu7Var) {
        this.d = cm7Var;
        this.a = fu7Var;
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
            cm7 cm7Var = this.d;
            int i2 = cm7Var.c;
            cm7Var.c = i + i2;
            if (!cm7Var.d) {
                cm7Var.d = true;
                while (true) {
                    try {
                        int i3 = cm7Var.c;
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
                            cm7Var.e();
                        } else if (z3) {
                            cm7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        cm7Var.d = false;
                    }
                }
            }
            if (this.b) {
                cm7Var.c(this);
            }
        }
    }

    public boolean d(n56 n56Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
