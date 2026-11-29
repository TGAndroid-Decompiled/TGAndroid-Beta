package defpackage;
public final class qc implements z96, tu2 {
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
        zi8 zi8Var = (zi8) obj;
        switch (b) {
            case 3:
                zi8Var.d(f);
                return;
            default:
                zi8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((mi8) obj).q(this.b);
    }
}
