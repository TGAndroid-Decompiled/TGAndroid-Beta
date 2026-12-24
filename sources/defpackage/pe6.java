package defpackage;
public final class pe6 extends y1 {
    public final oe6 a = new jq6();
    public final int b;
    public boolean c;

    public pe6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(ql0 ql0Var) {
        if (this.c) {
            ql0 ql0Var2 = (ql0) ((jq6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final ql0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final an2 h(ps3 ps3Var) {
        boolean z = false;
        if (ps3Var.h) {
            if (((jq6) this.a.c) != null) {
                ql0 e = ps3Var.h().e();
                this.c = ((e instanceof i88) || (e instanceof oe6)) ? true : true;
                return an2.a(ps3Var.e);
            }
            return null;
        }
        int i = ps3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new an2(-1, ps3Var.c + i2, false);
        }
        return null;
    }
}
