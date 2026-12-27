package defpackage;
public final class ek6 extends x1 {
    public final ck6 a;
    public boolean b;
    public int c;

    public ek6(ck6 ck6Var) {
        this.a = ck6Var;
    }

    @Override
    public final boolean b(en0 en0Var) {
        if (!(en0Var instanceof jk6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final en0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final zo2 h(cw3 cw3Var) {
        if (cw3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return zo2.a(cw3Var.b);
    }
}
