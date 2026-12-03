package defpackage;
public final class gb1 implements tu3 {
    public final byte a;
    public final mb1 b;

    public gb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override
    public final void a(nva nvaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                if (mb1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                mb1Var.d0 = f3;
                mb1Var.fragmentView.invalidate();
                return;
            default:
                mb1Var.G = f / 500.0f;
                mb1Var.fragmentView.invalidate();
                return;
        }
    }
}
