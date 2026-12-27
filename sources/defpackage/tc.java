package defpackage;
public final class tc implements bl6, fy2 {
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
        kx8 kx8Var = (kx8) obj;
        switch (b) {
            case 3:
                kx8Var.e(f);
                return;
            default:
                kx8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((xw8) obj).r(this.b);
    }
}
