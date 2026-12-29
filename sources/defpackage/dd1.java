package defpackage;
public final class dd1 extends uo {
    public final byte e0;
    public final ed1 f0;

    public dd1(ed1 ed1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = ed1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        ed1 ed1Var = this.f0;
        switch (b) {
            case 0:
                ed1Var.invalidateSelf();
                return;
            default:
                ed1Var.invalidateSelf();
                return;
        }
    }
}
