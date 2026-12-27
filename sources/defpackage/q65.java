package defpackage;
public final class q65 implements gz3 {
    public final byte a;
    public final t65 b;

    public q65(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.b(f / 1000.0f);
                return;
            default:
                t65Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
