package defpackage;
public final class g72 implements rfc {
    public final byte a;
    public final d82 b;
    public final int c;

    public g72(d82 d82Var, int i, byte b) {
        this.a = b;
        this.b = d82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.h0(i, (lj8) obj);
                return;
            default:
                d82Var.h0(i, new qj8((String) obj));
                return;
        }
    }
}
