package defpackage;
public final class jd1 implements mz3 {
    public final byte a;
    public final pd1 b;

    public jd1(pd1 pd1Var, byte b) {
        this.a = b;
        this.b = pd1Var;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        float f3;
        byte b = this.a;
        pd1 pd1Var = this.b;
        switch (b) {
            case 0:
                if (pd1Var.S) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                pd1Var.g0 = f3;
                pd1Var.fragmentView.invalidate();
                return;
            default:
                pd1Var.J = f / 500.0f;
                pd1Var.fragmentView.invalidate();
                return;
        }
    }
}
