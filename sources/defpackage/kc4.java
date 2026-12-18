package defpackage;
public final class kc4 implements yj6, kx2 {
    public final byte a;
    public final float b;

    public kc4(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 1:
                cw8Var.e(f);
                return;
            default:
                cw8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((pv8) obj).r(this.b);
    }
}
