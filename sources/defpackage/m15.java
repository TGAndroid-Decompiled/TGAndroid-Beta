package defpackage;
public final class m15 implements rv3 {
    public final byte a;
    public final p15 b;

    public m15(p15 p15Var, byte b) {
        this.a = b;
        this.b = p15Var;
    }

    @Override
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        p15 p15Var = this.b;
        switch (b) {
            case 0:
                p15Var.b(f / 1000.0f);
                return;
            default:
                p15Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
