package defpackage;
public final class dw0 implements qic {
    public final byte a;
    public final aw3 b;

    public dw0(aw3 aw3Var, byte b) {
        this.a = b;
        this.b = aw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        aw3 aw3Var = this.b;
        switch (b) {
            case 0:
                pl.v1(aw3Var);
                pl.f3((Runnable) obj, 80L);
                return;
            default:
                aw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
