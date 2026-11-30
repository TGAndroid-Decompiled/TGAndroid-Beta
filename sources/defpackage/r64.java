package defpackage;
public final class r64 implements e96, xt2 {
    public final byte a;
    public final float b;

    public r64(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        qi8 qi8Var = (qi8) obj;
        switch (b) {
            case 1:
                qi8Var.d(f);
                return;
            default:
                qi8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((di8) obj).q(this.b);
    }
}
