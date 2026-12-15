package defpackage;
public final class bd1 extends io {
    public final byte e0;
    public final cd1 f0;

    public bd1(cd1 cd1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = cd1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        cd1 cd1Var = this.f0;
        switch (b) {
            case 0:
                cd1Var.invalidateSelf();
                return;
            default:
                cd1Var.invalidateSelf();
                return;
        }
    }
}
