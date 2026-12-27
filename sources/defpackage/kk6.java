package defpackage;
public final class kk6 extends x1 {
    public final jk6 a = new ew6();
    public final int b;
    public boolean c;

    public kk6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(en0 en0Var) {
        if (this.c) {
            en0 en0Var2 = (en0) ((ew6) this.a.b);
            return true;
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
        boolean z = false;
        if (cw3Var.h) {
            if (((ew6) this.a.c) != null) {
                en0 e = cw3Var.h().e();
                this.c = ((e instanceof pe8) || (e instanceof jk6)) ? true : true;
                return zo2.a(cw3Var.e);
            }
            return null;
        }
        int i = cw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new zo2(-1, cw3Var.c + i2, false);
        }
        return null;
    }
}
