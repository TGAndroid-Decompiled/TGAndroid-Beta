package defpackage;
public final class j15 implements ov3 {
    public final byte a;
    public final m15 b;

    public j15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                m15Var.b(f / 1000.0f);
                return;
            default:
                m15Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
