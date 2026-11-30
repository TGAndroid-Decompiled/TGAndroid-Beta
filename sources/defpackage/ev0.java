package defpackage;
public final class ev0 implements ngc {
    public final byte a;
    public final lu3 b;

    public ev0(lu3 lu3Var, byte b) {
        this.a = b;
        this.b = lu3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lu3 lu3Var = this.b;
        switch (b) {
            case 0:
                hl.u1(lu3Var);
                hl.e3((Runnable) obj, 80L);
                return;
            default:
                lu3Var.H(((Integer) obj).intValue());
                return;
        }
    }
}
