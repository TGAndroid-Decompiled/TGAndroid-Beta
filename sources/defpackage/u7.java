package defpackage;
public final class u7 extends jo {
    public final byte e0;
    public final y7 f0;

    public u7(y7 y7Var, byte b) {
        super(false, true, true);
        this.e0 = b;
        this.f0 = y7Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        y7 y7Var = this.f0;
        switch (b) {
            case 0:
                y7Var.invalidate();
                return;
            default:
                y7Var.invalidate();
                return;
        }
    }
}
