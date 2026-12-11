package defpackage;
public final class q84 implements td6, sv2 {
    public final byte a;
    public final float b;

    public q84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        fo8 fo8Var = (fo8) obj;
        switch (b) {
            case 1:
                fo8Var.d(f);
                return;
            default:
                fo8Var.R(f);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        ((sn8) obj).q(this.b);
    }
}
