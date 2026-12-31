package defpackage;
public final class va6 extends x1 {
    public final ua6 a = new an6();
    public final int b;
    public boolean c;

    public va6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(cm0 cm0Var) {
        if (this.c) {
            cm0 cm0Var2 = (cm0) ((an6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final cm0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final yk2 h(mr3 mr3Var) {
        boolean z = false;
        if (mr3Var.h) {
            if (((an6) this.a.c) != null) {
                cm0 e = mr3Var.h().e();
                this.c = ((e instanceof d48) || (e instanceof ua6)) ? true : true;
                return yk2.a(mr3Var.e);
            }
            return null;
        }
        int i = mr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new yk2(-1, mr3Var.c + i2, false);
        }
        return null;
    }
}
