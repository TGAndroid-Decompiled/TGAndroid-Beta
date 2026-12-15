package defpackage;
public final class mw0 implements cnc {
    public final byte a;
    public final yw3 b;

    public mw0(yw3 yw3Var, byte b) {
        this.a = b;
        this.b = yw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yw3 yw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(yw3Var);
                bm.g3((Runnable) obj, 80L);
                return;
            default:
                yw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
