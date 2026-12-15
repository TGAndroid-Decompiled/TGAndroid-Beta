package defpackage;
public final class h94 implements se6, ew2 {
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
        jp8 jp8Var = (jp8) obj;
        switch (b) {
            case 1:
                jp8Var.c(f);
                return;
            default:
                jp8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((wo8) obj).q(this.b);
    }
}
