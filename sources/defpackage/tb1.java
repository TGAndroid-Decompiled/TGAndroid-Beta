package defpackage;
public final class tb1 implements ov3 {
    public final byte a;
    public final zb1 b;

    public tb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        zb1 zb1Var = this.b;
        switch (b) {
            case 0:
                if (zb1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                zb1Var.d0 = f3;
                zb1Var.fragmentView.invalidate();
                return;
            default:
                zb1Var.G = f / 500.0f;
                zb1Var.fragmentView.invalidate();
                return;
        }
    }
}
