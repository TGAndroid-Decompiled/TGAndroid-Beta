package defpackage;
public final class r84 implements ud6, uv2 {
    public final byte a;
    public final float b;

    public r84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        po8 po8Var = (po8) obj;
        switch (b) {
            case 1:
                po8Var.d(f);
                return;
            default:
                po8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((co8) obj).q(this.b);
    }
}
