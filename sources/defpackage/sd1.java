package defpackage;
public final class sd1 extends jo {
    public final byte e0;
    public final td1 f0;

    public sd1(td1 td1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = td1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        td1 td1Var = this.f0;
        switch (b) {
            case 0:
                td1Var.invalidateSelf();
                return;
            default:
                td1Var.invalidateSelf();
                return;
        }
    }
}
