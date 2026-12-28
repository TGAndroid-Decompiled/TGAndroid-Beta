package defpackage;
public final class ex3 extends uo {
    public final byte e0;
    public final nx3 f0;

    public ex3(nx3 nx3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = nx3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        nx3 nx3Var = this.f0;
        switch (b) {
            case 0:
                nx3Var.invalidate();
                return;
            default:
                nx3Var.invalidate();
                return;
        }
    }
}
