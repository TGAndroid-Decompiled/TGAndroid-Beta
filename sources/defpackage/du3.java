package defpackage;
public final class du3 extends hn {
    public final byte e0;
    public final lu3 f0;

    public du3(lu3 lu3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = lu3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        lu3 lu3Var = this.f0;
        switch (b) {
            case 0:
                lu3Var.invalidate();
                return;
            default:
                lu3Var.invalidate();
                return;
        }
    }
}
