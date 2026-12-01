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
        el8 el8Var = (el8) obj;
        switch (b) {
            case 1:
                el8Var.e(f);
                return;
            default:
                el8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((rk8) obj).q(this.b);
    }
}
