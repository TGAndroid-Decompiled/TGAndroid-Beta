package defpackage;
public final class q72 implements d8f {
    public final byte a;
    public final o82 b;
    public final int c;

    public q72(o82 o82Var, int i, byte b) {
        this.a = b;
        this.b = o82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.w0(i, (lp8) obj);
                return;
            default:
                o82Var.w0(i, new qp8((String) obj));
                return;
        }
    }
}
