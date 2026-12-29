package defpackage;
public final class de6 extends x1 {
    public final be6 a;
    public boolean b;
    public int c;

    public de6(be6 be6Var) {
        this.a = be6Var;
    }

    @Override
    public final boolean b(im0 im0Var) {
        if (!(im0Var instanceof ie6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final im0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final lm2 h(ct3 ct3Var) {
        if (ct3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return lm2.a(ct3Var.b);
    }
}
