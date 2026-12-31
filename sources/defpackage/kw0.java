package defpackage;
public final class kw0 implements yjf {
    public final byte a;
    public final xv3 b;

    public kw0(xv3 xv3Var, byte b) {
        this.a = b;
        this.b = xv3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xv3 xv3Var = this.b;
        switch (b) {
            case 0:
                pm.x1(xv3Var);
                pm.i3((Runnable) obj, 80L);
                return;
            default:
                xv3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
