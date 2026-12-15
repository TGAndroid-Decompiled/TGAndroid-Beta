package defpackage;
public final class g94 implements re6, ew2 {
    public final byte a;
    public final float b;

    public g94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ip8 ip8Var = (ip8) obj;
        switch (b) {
            case 1:
                ip8Var.c(f);
                return;
            default:
                ip8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((vo8) obj).q(this.b);
    }
}
