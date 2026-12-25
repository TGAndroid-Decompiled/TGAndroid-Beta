package defpackage;
public final class ik6 extends x1 {
    public final gk6 a;
    public boolean b;
    public int c;

    public ik6(gk6 gk6Var) {
        this.a = gk6Var;
    }

    @Override
    public final boolean b(hn0 hn0Var) {
        if (!(hn0Var instanceof nk6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final hn0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final fp2 h(gw3 gw3Var) {
        if (gw3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return fp2.a(gw3Var.b);
    }
}
