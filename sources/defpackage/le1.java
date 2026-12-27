package defpackage;
public final class le1 extends hp {
    public final byte e0;
    public final me1 f0;

    public le1(me1 me1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = me1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        me1 me1Var = this.f0;
        switch (b) {
            case 0:
                me1Var.invalidateSelf();
                return;
            default:
                me1Var.invalidateSelf();
                return;
        }
    }
}
