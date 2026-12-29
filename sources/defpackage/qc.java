package defpackage;
public final class qc implements af6, ov2 {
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
        sq8 sq8Var = (sq8) obj;
        switch (b) {
            case 3:
                sq8Var.e(f);
                return;
            default:
                sq8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((fq8) obj).q(this.b);
    }
}
