package defpackage;
public abstract class ng6 {
    public final lz7 a;
    public boolean b;
    public int c = -1;
    public final fq7 d;

    public ng6(fq7 fq7Var, lz7 lz7Var) {
        this.d = fq7Var;
        this.a = lz7Var;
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
            fq7 fq7Var = this.d;
            int i2 = fq7Var.c;
            fq7Var.c = i + i2;
            if (!fq7Var.d) {
                fq7Var.d = true;
                while (true) {
                    try {
                        int i3 = fq7Var.c;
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
                            fq7Var.e();
                        } else if (z3) {
                            fq7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        fq7Var.d = false;
                    }
                }
            }
            if (this.b) {
                fq7Var.c(this);
            }
        }
    }

    public boolean d(aa6 aa6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
