package defpackage;
public final class ez4 implements su3 {
    public final byte a;
    public final hz4 b;

    public ez4(hz4 hz4Var, byte b) {
        this.a = b;
        this.b = hz4Var;
    }

    @Override
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        hz4 hz4Var = this.b;
        switch (b) {
            case 0:
                hz4Var.b(f / 1000.0f);
                return;
            default:
                hz4Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
