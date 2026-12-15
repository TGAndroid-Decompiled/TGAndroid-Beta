package defpackage;
public final class o15 implements rv3 {
    public final byte a;
    public final r15 b;

    public o15(r15 r15Var, byte b) {
        this.a = b;
        this.b = r15Var;
    }

    @Override
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        r15 r15Var = this.b;
        switch (b) {
            case 0:
                r15Var.b(f / 1000.0f);
                return;
            default:
                r15Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
