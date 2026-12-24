package defpackage;
public final class kk6 extends x1 {
    public final ik6 a;
    public boolean b;
    public int c;

    public kk6(ik6 ik6Var) {
        this.a = ik6Var;
    }

    @Override
    public final boolean b(in0 in0Var) {
        if (!(in0Var instanceof pk6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final in0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final hp2 h(iw3 iw3Var) {
        if (iw3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return hp2.a(iw3Var.b);
    }
}
