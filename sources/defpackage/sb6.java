package defpackage;
public final class sb6 extends y1 {
    public final qb6 a;
    public boolean b;
    public int c;

    public sb6(qb6 qb6Var) {
        this.a = qb6Var;
    }

    @Override
    public final boolean b(ll0 ll0Var) {
        if (!(ll0Var instanceof xb6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final ll0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final lm2 h(tr3 tr3Var) {
        if (tr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return lm2.a(tr3Var.b);
    }
}
