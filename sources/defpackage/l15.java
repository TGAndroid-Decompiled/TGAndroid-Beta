package defpackage;
public final class l15 implements qv3 {
    public final byte a;
    public final o15 b;

    public l15(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.b(f / 1000.0f);
                return;
            default:
                o15Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
