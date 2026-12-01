package defpackage;
public final class oa6 extends y1 {
    public final na6 a = new em6();
    public final int b;
    public boolean c;

    public oa6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(sk0 sk0Var) {
        if (this.c) {
            sk0 sk0Var2 = (sk0) ((em6) this.a.b);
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
    public final tl2 h(tq3 tq3Var) {
        boolean z = false;
        if (tq3Var.h) {
            if (((em6) this.a.c) != null) {
                sk0 e = tq3Var.h().e();
                this.c = ((e instanceof j28) || (e instanceof na6)) ? true : true;
                return tl2.a(tq3Var.e);
            }
            return null;
        }
        int i = tq3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new tl2(-1, tq3Var.c + i2, false);
        }
        return null;
    }
}
