package defpackage;
public final class ok6 extends x1 {
    public final nk6 a = new iw6();
    public final int b;
    public boolean c;

    public ok6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(hn0 hn0Var) {
        if (this.c) {
            hn0 hn0Var2 = (hn0) ((iw6) this.a.b);
            return true;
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
        boolean z = false;
        if (gw3Var.h) {
            if (((iw6) this.a.c) != null) {
                hn0 e = gw3Var.h().e();
                this.c = ((e instanceof ud8) || (e instanceof nk6)) ? true : true;
                return fp2.a(gw3Var.e);
            }
            return null;
        }
        int i = gw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new fp2(-1, gw3Var.c + i2, false);
        }
        return null;
    }
}
