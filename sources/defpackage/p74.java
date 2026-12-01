package defpackage;
public final class p74 implements fb6, ru2 {
    public final byte a;
    public final float b;

    public p74(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        cl8 cl8Var = (cl8) obj;
        switch (b) {
            case 1:
                cl8Var.e(f);
                return;
            default:
                cl8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((pk8) obj).q(this.b);
    }
}
