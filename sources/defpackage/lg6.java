package defpackage;
public abstract class lg6 {
    public final jz7 a;
    public boolean b;
    public int c = -1;
    public final dq7 d;

    public lg6(dq7 dq7Var, jz7 jz7Var) {
        this.d = dq7Var;
        this.a = jz7Var;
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
            dq7 dq7Var = this.d;
            int i2 = dq7Var.c;
            dq7Var.c = i + i2;
            if (!dq7Var.d) {
                dq7Var.d = true;
                while (true) {
                    try {
                        int i3 = dq7Var.c;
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
                            dq7Var.e();
                        } else if (z3) {
                            dq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        dq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                dq7Var.c(this);
            }
        }
    }

    public boolean d(y96 y96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
