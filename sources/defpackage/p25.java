package defpackage;
public final class p25 implements fw3 {
    public final byte a;
    public final s25 b;

    public p25(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.b(f / 1000.0f);
                return;
            default:
                s25Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
