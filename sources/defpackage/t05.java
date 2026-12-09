package defpackage;
public final class t05 implements cv3 {
    public final byte a;
    public final w05 b;

    public t05(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.b(f / 1000.0f);
                return;
            default:
                w05Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
