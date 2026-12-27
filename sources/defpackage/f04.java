package defpackage;
public final class f04 extends hp {
    public final byte e0;
    public final o04 f0;

    public f04(o04 o04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = o04Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        o04 o04Var = this.f0;
        switch (b) {
            case 0:
                o04Var.invalidate();
                return;
            default:
                o04Var.invalidate();
                return;
        }
    }
}
