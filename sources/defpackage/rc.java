package defpackage;
public final class rc implements mb6, zt2 {
    public final byte a;
    public final float b;

    public rc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        yl8 yl8Var = (yl8) obj;
        switch (b) {
            case 3:
                yl8Var.c(f);
                return;
            default:
                yl8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((ll8) obj).q(this.b);
    }
}
