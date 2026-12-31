package defpackage;
public final class a05 implements qu3 {
    public final byte a;
    public final d05 b;

    public a05(d05 d05Var, byte b) {
        this.a = b;
        this.b = d05Var;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                d05Var.b(f / 1000.0f);
                return;
            default:
                d05Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
