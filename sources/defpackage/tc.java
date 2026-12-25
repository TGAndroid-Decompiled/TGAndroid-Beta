package defpackage;
public final class tc implements fl6, ly2 {
    public final byte a;
    public final float b;

    public tc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        pw8 pw8Var = (pw8) obj;
        switch (b) {
            case 3:
                pw8Var.e(f);
                return;
            default:
                pw8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((cw8) obj).r(this.b);
    }
}
