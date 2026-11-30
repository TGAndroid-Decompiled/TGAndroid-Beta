package defpackage;
public final class j62 implements gfc {
    public final byte a;
    public final g72 b;
    public final int c;

    public j62(g72 g72Var, int i, byte b) {
        this.a = b;
        this.b = g72Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.g0(i, (bj8) obj);
                return;
            default:
                g72Var.g0(i, new gj8((String) obj));
                return;
        }
    }
}
