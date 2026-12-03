package defpackage;
public final class bb6 extends y1 {
    public final za6 a;
    public boolean b;
    public int c;

    public bb6(za6 za6Var) {
        this.a = za6Var;
    }

    @Override
    public final boolean b(el0 el0Var) {
        if (!(el0Var instanceof gb6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final el0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return hm2.a(nr3Var.b);
    }
}
