package defpackage;
public final class ev0 implements gfc {
    public final byte a;
    public final hu3 b;

    public ev0(hu3 hu3Var, byte b) {
        this.a = b;
        this.b = hu3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hu3 hu3Var = this.b;
        switch (b) {
            case 0:
                gl.u1(hu3Var);
                gl.e3((Runnable) obj, 80L);
                return;
            default:
                hu3Var.H(((Integer) obj).intValue());
                return;
        }
    }
}
