package defpackage;
public final class dd6 extends y1 {
    public final cd6 a = new vo6();
    public final int b;
    public boolean c;

    public dd6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(ql0 ql0Var) {
        if (this.c) {
            ql0 ql0Var2 = (ql0) ((vo6) this.a.b);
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
    public final qm2 h(xr3 xr3Var) {
        boolean z = false;
        if (xr3Var.h) {
            if (((vo6) this.a.c) != null) {
                ql0 e = xr3Var.h().e();
                this.c = ((e instanceof v58) || (e instanceof cd6)) ? true : true;
                return qm2.a(xr3Var.e);
            }
            return null;
        }
        int i = xr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new qm2(-1, xr3Var.c + i2, false);
        }
        return null;
    }
}
