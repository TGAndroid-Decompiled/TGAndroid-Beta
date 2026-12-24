package defpackage;
public final class l04 extends jp {
    public final byte e0;
    public final t04 f0;

    public l04(t04 t04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = t04Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        t04 t04Var = this.f0;
        switch (b) {
            case 0:
                t04Var.invalidate();
                return;
            default:
                t04Var.invalidate();
                return;
        }
    }
}
