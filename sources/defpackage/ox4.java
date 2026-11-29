package defpackage;
public final class ox4 implements zt3 {
    public final byte a;
    public final rx4 b;

    public ox4(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.b(f / 1000.0f);
                return;
            default:
                rx4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
