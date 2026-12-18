package defpackage;
public abstract class rl6 {
    public final m58 a;
    public boolean b;
    public int c = -1;
    public final ew7 d;

    public rl6(ew7 ew7Var, m58 m58Var) {
        this.d = ew7Var;
        this.a = m58Var;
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
            ew7 ew7Var = this.d;
            int i2 = ew7Var.c;
            ew7Var.c = i + i2;
            if (!ew7Var.d) {
                ew7Var.d = true;
                while (true) {
                    try {
                        int i3 = ew7Var.c;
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
                            ew7Var.e();
                        } else if (z3) {
                            ew7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        ew7Var.d = false;
                    }
                }
            }
            if (this.b) {
                ew7Var.c(this);
            }
        }
    }

    public boolean d(ef6 ef6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
