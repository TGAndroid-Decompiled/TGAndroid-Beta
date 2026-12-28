package defpackage;
public final class fe6 extends x1 {
    public final ee6 a = new wp6();
    public final int b;
    public boolean c;

    public fe6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(im0 im0Var) {
        if (this.c) {
            im0 im0Var2 = (im0) ((wp6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final im0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final km2 h(bt3 bt3Var) {
        boolean z = false;
        if (bt3Var.h) {
            if (((wp6) this.a.c) != null) {
                im0 e = bt3Var.h().e();
                this.c = ((e instanceof v68) || (e instanceof ee6)) ? true : true;
                return km2.a(bt3Var.e);
            }
            return null;
        }
        int i = bt3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new km2(-1, bt3Var.c + i2, false);
        }
        return null;
    }
}
