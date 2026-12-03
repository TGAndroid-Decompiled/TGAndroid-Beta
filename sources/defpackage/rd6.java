package defpackage;
public abstract class rd6 {
    public final zv7 a;
    public boolean b;
    public int c = -1;
    public final rn7 d;

    public rd6(rn7 rn7Var, zv7 zv7Var) {
        this.d = rn7Var;
        this.a = zv7Var;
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
            rn7 rn7Var = this.d;
            int i2 = rn7Var.c;
            rn7Var.c = i + i2;
            if (!rn7Var.d) {
                rn7Var.d = true;
                while (true) {
                    try {
                        int i3 = rn7Var.c;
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
                            rn7Var.e();
                        } else if (z3) {
                            rn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        rn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                rn7Var.c(this);
            }
        }
    }

    public boolean d(e76 e76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
