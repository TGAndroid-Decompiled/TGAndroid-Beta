package defpackage;
public final class hj6 extends x1 {
    public final gj6 a = new bv6();
    public final int b;
    public boolean c;

    public hj6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(hm0 hm0Var) {
        if (this.c) {
            hm0 hm0Var2 = (hm0) ((bv6) this.a.b);
            return true;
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
        boolean z = false;
        if (bv3Var.h) {
            if (((bv6) this.a.c) != null) {
                hm0 e = bv3Var.h().e();
                this.c = ((e instanceof fd8) || (e instanceof gj6)) ? true : true;
                return fo2.a(bv3Var.e);
            }
            return null;
        }
        int i = bv3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new fo2(-1, bv3Var.c + i2, false);
        }
        return null;
    }
}
