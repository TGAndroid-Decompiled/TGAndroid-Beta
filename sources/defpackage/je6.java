package defpackage;
public final class je6 extends x1 {
    public final ie6 a = new rq6();
    public final int b;
    public boolean c;

    public je6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(im0 im0Var) {
        if (this.c) {
            im0 im0Var2 = (im0) ((rq6) this.a.b);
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
    public final lm2 h(ct3 ct3Var) {
        boolean z = false;
        if (ct3Var.h) {
            if (((rq6) this.a.c) != null) {
                im0 e = ct3Var.h().e();
                this.c = ((e instanceof n88) || (e instanceof ie6)) ? true : true;
                return lm2.a(ct3Var.e);
            }
            return null;
        }
        int i = ct3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new lm2(-1, ct3Var.c + i2, false);
        }
        return null;
    }
}
