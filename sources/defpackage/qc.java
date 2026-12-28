package defpackage;
public final class qc implements we6, nv2 {
    public final byte a;
    public final float b;

    public qc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ap8 ap8Var = (ap8) obj;
        switch (b) {
            case 3:
                ap8Var.e(f);
                return;
            default:
                ap8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((no8) obj).q(this.b);
    }
}
