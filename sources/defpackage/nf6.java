package defpackage;
public abstract class nf6 {
    public final vy7 a;
    public boolean b;
    public int c = -1;
    public final qp7 d;

    public nf6(qp7 qp7Var, vy7 vy7Var) {
        this.d = qp7Var;
        this.a = vy7Var;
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
            qp7 qp7Var = this.d;
            int i2 = qp7Var.c;
            qp7Var.c = i + i2;
            if (!qp7Var.d) {
                qp7Var.d = true;
                while (true) {
                    try {
                        int i3 = qp7Var.c;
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
                            qp7Var.e();
                        } else if (z3) {
                            qp7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        qp7Var.d = false;
                    }
                }
            }
            if (this.b) {
                qp7Var.c(this);
            }
        }
    }

    public boolean d(b96 b96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
