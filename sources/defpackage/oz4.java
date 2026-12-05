package defpackage;
public final class oz4 implements uu3 {
    public final byte a;
    public final rz4 b;

    public oz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.b(f / 1000.0f);
                return;
            default:
                rz4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
