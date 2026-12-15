package defpackage;
public final class sd6 extends y1 {
    public final qd6 a;
    public boolean b;
    public int c;

    public sd6(qd6 qd6Var) {
        this.a = qd6Var;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (!(rl0Var instanceof xd6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final cn2 h(js3 js3Var) {
        if (js3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return cn2.a(js3Var.b);
    }
}
