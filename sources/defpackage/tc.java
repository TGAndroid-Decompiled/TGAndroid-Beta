package defpackage;
public final class tc implements hl6, ny2 {
    public final byte a;
    public final float b;

    public tc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        px8 px8Var = (px8) obj;
        switch (b) {
            case 3:
                px8Var.e(f);
                return;
            default:
                px8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((cx8) obj).r(this.b);
    }
}
