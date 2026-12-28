package defpackage;
public final class cd1 extends uo {
    public final byte e0;
    public final dd1 f0;

    public cd1(dd1 dd1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = dd1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        dd1 dd1Var = this.f0;
        switch (b) {
            case 0:
                dd1Var.invalidateSelf();
                return;
            default:
                dd1Var.invalidateSelf();
                return;
        }
    }
}
