package defpackage;
public final class lb1 implements yu3 {
    public final byte a;
    public final rb1 b;

    public lb1(rb1 rb1Var, byte b) {
        this.a = b;
        this.b = rb1Var;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        rb1 rb1Var = this.b;
        switch (b) {
            case 0:
                if (rb1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                rb1Var.d0 = f3;
                rb1Var.fragmentView.invalidate();
                return;
            default:
                rb1Var.G = f / 500.0f;
                rb1Var.fragmentView.invalidate();
                return;
        }
    }
}
