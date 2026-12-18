package defpackage;
public final class p55 implements ey3 {
    public final byte a;
    public final s55 b;

    public p55(s55 s55Var, byte b) {
        this.a = b;
        this.b = s55Var;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                s55Var.b(f / 1000.0f);
                return;
            default:
                s55Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
