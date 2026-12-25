package defpackage;
public final class hd1 implements kz3 {
    public final byte a;
    public final nd1 b;

    public hd1(nd1 nd1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        float f3;
        byte b = this.a;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                if (nd1Var.S) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                nd1Var.g0 = f3;
                nd1Var.fragmentView.invalidate();
                return;
            default:
                nd1Var.J = f / 500.0f;
                nd1Var.fragmentView.invalidate();
                return;
        }
    }
}
