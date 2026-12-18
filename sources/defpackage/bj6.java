package defpackage;
public final class bj6 extends x1 {
    public final zi6 a;
    public boolean b;
    public int c;

    public bj6(zi6 zi6Var) {
        this.a = zi6Var;
    }

    @Override
    public final boolean b(hm0 hm0Var) {
        if (!(hm0Var instanceof gj6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final hm0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final fo2 h(bv3 bv3Var) {
        if (bv3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return fo2.a(bv3Var.b);
    }
}
