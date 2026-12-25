package defpackage;
public final class v92 implements cxc {
    public final byte a;
    public final ta2 b;
    public final int c;

    public v92(ta2 ta2Var, int i, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2Var.w0(i, (ax8) obj);
                return;
            default:
                ta2Var.w0(i, new fx8((String) obj));
                return;
        }
    }
}
