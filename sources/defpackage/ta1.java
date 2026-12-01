package defpackage;
public final class ta1 implements yt3 {
    public final byte a;
    public final za1 b;

    public ta1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override
    public final void a(uua uuaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                if (za1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                za1Var.d0 = f3;
                za1Var.fragmentView.invalidate();
                return;
            default:
                za1Var.G = f / 500.0f;
                za1Var.fragmentView.invalidate();
                return;
        }
    }
}
