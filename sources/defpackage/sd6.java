package defpackage;
public abstract class sd6 {
    public final aw7 a;
    public boolean b;
    public int c = -1;
    public final sn7 d;

    public sd6(sn7 sn7Var, aw7 aw7Var) {
        this.d = sn7Var;
        this.a = aw7Var;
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
            sn7 sn7Var = this.d;
            int i2 = sn7Var.c;
            sn7Var.c = i + i2;
            if (!sn7Var.d) {
                sn7Var.d = true;
                while (true) {
                    try {
                        int i3 = sn7Var.c;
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
                            sn7Var.e();
                        } else if (z3) {
                            sn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        sn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                sn7Var.c(this);
            }
        }
    }

    public boolean d(f76 f76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
