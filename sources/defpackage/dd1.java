package defpackage;
public final class dd1 implements gz3 {
    public final byte a;
    public final jd1 b;

    public dd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        float f3;
        byte b = this.a;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                if (jd1Var.S) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                jd1Var.g0 = f3;
                jd1Var.fragmentView.invalidate();
                return;
            default:
                jd1Var.J = f / 500.0f;
                jd1Var.fragmentView.invalidate();
                return;
        }
    }
}
