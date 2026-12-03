package defpackage;
public final class s7 extends un {
    public final byte e0;
    public final w7 f0;

    public s7(w7 w7Var, byte b) {
        super(false, true, true);
        this.e0 = b;
        this.f0 = w7Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        w7 w7Var = this.f0;
        switch (b) {
            case 0:
                w7Var.invalidate();
                return;
            default:
                w7Var.invalidate();
                return;
        }
    }
}
