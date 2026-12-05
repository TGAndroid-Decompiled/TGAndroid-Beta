package defpackage;
public abstract class de6 {
    public final jx7 a;
    public boolean b;
    public int c = -1;
    public final do7 d;

    public de6(do7 do7Var, jx7 jx7Var) {
        this.d = do7Var;
        this.a = jx7Var;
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
            do7 do7Var = this.d;
            int i2 = do7Var.c;
            do7Var.c = i + i2;
            if (!do7Var.d) {
                do7Var.d = true;
                while (true) {
                    try {
                        int i3 = do7Var.c;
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
                            do7Var.e();
                        } else if (z3) {
                            do7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        do7Var.d = false;
                    }
                }
            }
            if (this.b) {
                do7Var.c(this);
            }
        }
    }

    public boolean d(p76 p76Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
