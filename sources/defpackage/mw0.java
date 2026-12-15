package defpackage;
public final class mw0 implements qmc {
    public final byte a;
    public final vw3 b;

    public mw0(vw3 vw3Var, byte b) {
        this.a = b;
        this.b = vw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(vw3Var);
                bm.g3((Runnable) obj, 80L);
                return;
            default:
                vw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
