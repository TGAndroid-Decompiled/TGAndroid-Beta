package defpackage;
public final class qv0 implements phc {
    public final byte a;
    public final fv3 b;

    public qv0(fv3 fv3Var, byte b) {
        this.a = b;
        this.b = fv3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fv3 fv3Var = this.b;
        switch (b) {
            case 0:
                gl.u1(fv3Var);
                gl.e3((Runnable) obj, 80L);
                return;
            default:
                fv3Var.H(((Integer) obj).intValue());
                return;
        }
    }
}
