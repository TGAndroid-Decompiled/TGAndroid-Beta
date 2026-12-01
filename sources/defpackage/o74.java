package defpackage;
public final class o74 implements fb6, ru2 {
    public final byte a;
    public final float b;

    public o74(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        al8 al8Var = (al8) obj;
        switch (b) {
            case 1:
                al8Var.e(f);
                return;
            default:
                al8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((nk8) obj).q(this.b);
    }
}
