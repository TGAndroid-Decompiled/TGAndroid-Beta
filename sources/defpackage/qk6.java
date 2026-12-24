package defpackage;
public final class qk6 extends x1 {
    public final pk6 a = new lw6();
    public final int b;
    public boolean c;

    public qk6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(in0 in0Var) {
        if (this.c) {
            in0 in0Var2 = (in0) ((lw6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final in0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final hp2 h(iw3 iw3Var) {
        boolean z = false;
        if (iw3Var.h) {
            if (((lw6) this.a.c) != null) {
                in0 e = iw3Var.h().e();
                this.c = ((e instanceof ue8) || (e instanceof pk6)) ? true : true;
                return hp2.a(iw3Var.e);
            }
            return null;
        }
        int i = iw3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new hp2(-1, iw3Var.c + i2, false);
        }
        return null;
    }
}
