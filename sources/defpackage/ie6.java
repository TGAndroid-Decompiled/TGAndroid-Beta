package defpackage;
public abstract class ie6 {
    public final qx7 a;
    public boolean b;
    public int c = -1;
    public final jo7 d;

    public ie6(jo7 jo7Var, qx7 qx7Var) {
        this.d = jo7Var;
        this.a = qx7Var;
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
            jo7 jo7Var = this.d;
            int i2 = jo7Var.c;
            jo7Var.c = i + i2;
            if (!jo7Var.d) {
                jo7Var.d = true;
                while (true) {
                    try {
                        int i3 = jo7Var.c;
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
                            jo7Var.e();
                        } else if (z3) {
                            jo7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        jo7Var.d = false;
                    }
                }
            }
            if (this.b) {
                jo7Var.c(this);
            }
        }
    }

    public boolean d(u76 u76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
