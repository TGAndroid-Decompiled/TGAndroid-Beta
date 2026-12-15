package defpackage;
public final class ud6 extends y1 {
    public final sd6 a;
    public boolean b;
    public int c;

    public ud6(sd6 sd6Var) {
        this.a = sd6Var;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (!(rl0Var instanceof zd6)) {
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
    public final cn2 h(ls3 ls3Var) {
        if (ls3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return cn2.a(ls3Var.b);
    }
}
