package defpackage;
public final class pa6 extends x1 {
    public final na6 a;
    public boolean b;
    public int c;

    public pa6(na6 na6Var) {
        this.a = na6Var;
    }

    @Override
    public final boolean b(cm0 cm0Var) {
        if (!(cm0Var instanceof ua6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final cm0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final yk2 h(mr3 mr3Var) {
        if (mr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return yk2.a(mr3Var.b);
    }
}
