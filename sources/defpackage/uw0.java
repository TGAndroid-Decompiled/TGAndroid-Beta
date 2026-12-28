package defpackage;
public final class uw0 implements d8f {
    public final byte a;
    public final nx3 b;

    public uw0(nx3 nx3Var, byte b) {
        this.a = b;
        this.b = nx3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nx3 nx3Var = this.b;
        switch (b) {
            case 0:
                nm.x1(nx3Var);
                nm.i3((Runnable) obj, 80L);
                return;
            default:
                nx3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
