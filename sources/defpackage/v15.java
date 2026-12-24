package defpackage;
public final class v15 implements sv3 {
    public final byte a;
    public final y15 b;

    public v15(y15 y15Var, byte b) {
        this.a = b;
        this.b = y15Var;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                y15Var.b(f / 1000.0f);
                return;
            default:
                y15Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
