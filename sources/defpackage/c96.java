package defpackage;
public final class c96 extends y1 {
    public final a96 a;
    public boolean b;
    public int c;

    public c96(a96 a96Var) {
        this.a = a96Var;
    }

    @Override
    public final boolean b(hl0 hl0Var) {
        if (!(hl0Var instanceof h96)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final hl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final xl2 h(tq3 tq3Var) {
        if (tq3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return xl2.a(tq3Var.b);
    }
}
