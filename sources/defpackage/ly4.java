package defpackage;
public final class ly4 implements zt3 {
    public final byte a;
    public final oy4 b;

    public ly4(oy4 oy4Var, byte b) {
        this.a = b;
        this.b = oy4Var;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                oy4Var.b(f / 1000.0f);
                return;
            default:
                oy4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
