package defpackage;
public final class h94 implements ue6, ew2 {
    public final byte a;
    public final float b;

    public h94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        lp8 lp8Var = (lp8) obj;
        switch (b) {
            case 1:
                lp8Var.c(f);
                return;
            default:
                lp8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((yo8) obj).q(this.b);
    }
}
