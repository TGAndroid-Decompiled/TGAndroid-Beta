package defpackage;
public final class hb6 extends y1 {
    public final gb6 a = new xm6();
    public final int b;
    public boolean c;

    public hb6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(el0 el0Var) {
        if (this.c) {
            el0 el0Var2 = (el0) ((xm6) this.a.b);
            return true;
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
        boolean z = false;
        if (nr3Var.h) {
            if (((xm6) this.a.c) != null) {
                el0 e = nr3Var.h().e();
                this.c = ((e instanceof y28) || (e instanceof gb6)) ? true : true;
                return hm2.a(nr3Var.e);
            }
            return null;
        }
        int i = nr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hm2(-1, nr3Var.c + i2, false);
        }
        return null;
    }
}
