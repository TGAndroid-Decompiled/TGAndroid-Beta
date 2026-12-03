package defpackage;
public final class jb6 extends y1 {
    public final ib6 a = new zm6();
    public final int b;
    public boolean c;

    public jb6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(fl0 fl0Var) {
        if (this.c) {
            fl0 fl0Var2 = (fl0) ((zm6) this.a.b);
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
    public final im2 h(or3 or3Var) {
        boolean z = false;
        if (or3Var.h) {
            if (((zm6) this.a.c) != null) {
                fl0 e = or3Var.h().e();
                this.c = ((e instanceof z28) || (e instanceof ib6)) ? true : true;
                return im2.a(or3Var.e);
            }
            return null;
        }
        int i = or3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new im2(-1, or3Var.c + i2, false);
        }
        return null;
    }
}
