package defpackage;
public final class qb1 implements sv3 {
    public final byte a;
    public final wb1 b;

    public qb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        float f3;
        byte b = this.a;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                if (wb1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                wb1Var.d0 = f3;
                wb1Var.fragmentView.invalidate();
                return;
            default:
                wb1Var.G = f / 500.0f;
                wb1Var.fragmentView.invalidate();
                return;
        }
    }
}
