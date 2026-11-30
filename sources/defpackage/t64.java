package defpackage;
public final class t64 implements ha6, xt2 {
    public final byte a;
    public final float b;

    public t64(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        yj8 yj8Var = (yj8) obj;
        switch (b) {
            case 1:
                yj8Var.d(f);
                return;
            default:
                yj8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((lj8) obj).q(this.b);
    }
}
