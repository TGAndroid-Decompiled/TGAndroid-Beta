package defpackage;
public final class qb1 extends gn {
    public final byte e0;
    public final rb1 f0;

    public qb1(rb1 rb1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = rb1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        rb1 rb1Var = this.f0;
        switch (b) {
            case 0:
                rb1Var.invalidateSelf();
                return;
            default:
                rb1Var.invalidateSelf();
                return;
        }
    }
}
