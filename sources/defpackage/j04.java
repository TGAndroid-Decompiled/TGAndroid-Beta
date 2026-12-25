package defpackage;
public final class j04 extends jp {
    public final byte e0;
    public final r04 f0;

    public j04(r04 r04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = r04Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        r04 r04Var = this.f0;
        switch (b) {
            case 0:
                r04Var.invalidate();
                return;
            default:
                r04Var.invalidate();
                return;
        }
    }
}
