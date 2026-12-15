package defpackage;
public abstract class kg6 {
    public final iz7 a;
    public boolean b;
    public int c = -1;
    public final cq7 d;

    public kg6(cq7 cq7Var, iz7 iz7Var) {
        this.d = cq7Var;
        this.a = iz7Var;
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
            cq7 cq7Var = this.d;
            int i2 = cq7Var.c;
            cq7Var.c = i + i2;
            if (!cq7Var.d) {
                cq7Var.d = true;
                while (true) {
                    try {
                        int i3 = cq7Var.c;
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
                            cq7Var.e();
                        } else if (z3) {
                            cq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        cq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                cq7Var.c(this);
            }
        }
    }

    public boolean d(x96 x96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
