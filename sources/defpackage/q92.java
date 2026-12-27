package defpackage;
public final class q92 implements qhe {
    public final byte a;
    public final oa2 b;
    public final int c;

    public q92(oa2 oa2Var, int i, byte b) {
        this.a = b;
        this.b = oa2Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.w0(i, (vx8) obj);
                return;
            default:
                oa2Var.w0(i, new ay8((String) obj));
                return;
        }
    }
}
