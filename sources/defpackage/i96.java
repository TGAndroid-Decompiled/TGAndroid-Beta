package defpackage;
public final class i96 extends y1 {
    public final h96 a = new yk6();
    public final int b;
    public boolean c;

    public i96(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(hl0 hl0Var) {
        if (this.c) {
            hl0 hl0Var2 = (hl0) ((yk6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final hl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final xl2 h(tq3 tq3Var) {
        boolean z = false;
        if (tq3Var.h) {
            if (((yk6) this.a.c) != null) {
                hl0 e = tq3Var.h().e();
                this.c = ((e instanceof j08) || (e instanceof h96)) ? true : true;
                return xl2.a(tq3Var.e);
            }
            return null;
        }
        int i = tq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new xl2(-1, tq3Var.c + i2, false);
        }
        return null;
    }
}
