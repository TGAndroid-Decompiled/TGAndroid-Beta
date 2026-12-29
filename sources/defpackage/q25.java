package defpackage;
public final class q25 implements gw3 {
    public final byte a;
    public final t25 b;

    public q25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                t25Var.b(f / 1000.0f);
                return;
            default:
                t25Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
