package defpackage;
public abstract class ig6 {
    public final fz7 a;
    public boolean b;
    public int c = -1;
    public final zp7 d;

    public ig6(zp7 zp7Var, fz7 fz7Var) {
        this.d = zp7Var;
        this.a = fz7Var;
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
            zp7 zp7Var = this.d;
            int i2 = zp7Var.c;
            zp7Var.c = i + i2;
            if (!zp7Var.d) {
                zp7Var.d = true;
                while (true) {
                    try {
                        int i3 = zp7Var.c;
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
                            zp7Var.e();
                        } else if (z3) {
                            zp7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        zp7Var.d = false;
                    }
                }
            }
            if (this.b) {
                zp7Var.c(this);
            }
        }
    }

    public boolean d(v96 v96Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
