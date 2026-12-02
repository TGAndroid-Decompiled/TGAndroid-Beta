package defpackage;
public final class fb1 implements su3 {
    public final byte a;
    public final lb1 b;

    public fb1(lb1 lb1Var, byte b) {
        this.a = b;
        this.b = lb1Var;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        lb1 lb1Var = this.b;
        switch (b) {
            case 0:
                if (lb1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                lb1Var.d0 = f3;
                lb1Var.fragmentView.invalidate();
                return;
            default:
                lb1Var.G = f / 500.0f;
                lb1Var.fragmentView.invalidate();
                return;
        }
    }
}
