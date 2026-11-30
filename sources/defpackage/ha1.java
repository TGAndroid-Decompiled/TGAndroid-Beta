package defpackage;
public final class ha1 implements at3 {
    public final byte a;
    public final na1 b;

    public ha1(na1 na1Var, byte b) {
        this.a = b;
        this.b = na1Var;
    }

    @Override
    public final void a(hsa hsaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        na1 na1Var = this.b;
        switch (b) {
            case 0:
                if (na1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                na1Var.d0 = f3;
                na1Var.fragmentView.invalidate();
                return;
            default:
                na1Var.G = f / 500.0f;
                na1Var.fragmentView.invalidate();
                return;
        }
    }
}
