package defpackage;
public final class a82 implements glc {
    public final byte a;
    public final x82 b;
    public final int c;

    public a82(x82 x82Var, int i, byte b) {
        this.a = b;
        this.b = x82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.v0(i, (ap8) obj);
                return;
            default:
                x82Var.v0(i, new fp8((String) obj));
                return;
        }
    }
}
