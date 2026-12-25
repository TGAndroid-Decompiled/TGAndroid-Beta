package defpackage;
public final class t65 implements kz3 {
    public final byte a;
    public final w65 b;

    public t65(w65 w65Var, byte b) {
        this.a = b;
        this.b = w65Var;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        w65 w65Var = this.b;
        switch (b) {
            case 0:
                w65Var.b(f / 1000.0f);
                return;
            default:
                w65Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
