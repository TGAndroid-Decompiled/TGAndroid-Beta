package defpackage;
public final class oa6 extends y1 {
    public final na6 a = new fm6();
    public final int b;
    public boolean c;

    public oa6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(sk0 sk0Var) {
        if (this.c) {
            sk0 sk0Var2 = (sk0) ((fm6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final sk0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final tl2 h(uq3 uq3Var) {
        boolean z = false;
        if (uq3Var.h) {
            if (((fm6) this.a.c) != null) {
                sk0 e = uq3Var.h().e();
                this.c = ((e instanceof i28) || (e instanceof na6)) ? true : true;
                return tl2.a(uq3Var.e);
            }
            return null;
        }
        int i = uq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new tl2(-1, uq3Var.c + i2, false);
        }
        return null;
    }
}
