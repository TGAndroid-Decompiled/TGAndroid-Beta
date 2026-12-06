package defpackage;
public final class iw0 implements mkc {
    public final byte a;
    public final fw3 b;

    public iw0(fw3 fw3Var, byte b) {
        this.a = b;
        this.b = fw3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fw3 fw3Var = this.b;
        switch (b) {
            case 0:
                ul.v1(fw3Var);
                ul.f3((Runnable) obj, 80L);
                return;
            default:
                fw3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
