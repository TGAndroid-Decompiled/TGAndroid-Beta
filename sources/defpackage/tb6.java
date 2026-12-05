package defpackage;
public final class tb6 extends y1 {
    public final sb6 a = new jn6();
    public final int b;
    public boolean c;

    public tb6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(fl0 fl0Var) {
        if (this.c) {
            fl0 fl0Var2 = (fl0) ((jn6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final fl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final hm2 h(pr3 pr3Var) {
        boolean z = false;
        if (pr3Var.h) {
            if (((jn6) this.a.c) != null) {
                fl0 e = pr3Var.h().e();
                this.c = ((e instanceof h48) || (e instanceof sb6)) ? true : true;
                return hm2.a(pr3Var.e);
            }
            return null;
        }
        int i = pr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hm2(-1, pr3Var.c + i2, false);
        }
        return null;
    }
}
