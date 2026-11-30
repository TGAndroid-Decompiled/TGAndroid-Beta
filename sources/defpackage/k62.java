package defpackage;
public final class k62 implements ngc {
    public final byte a;
    public final h72 b;
    public final int c;

    public k62(h72 h72Var, int i, byte b) {
        this.a = b;
        this.b = h72Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        h72 h72Var = this.b;
        switch (b) {
            case 0:
                h72Var.h0(i, (kk8) obj);
                return;
            default:
                h72Var.h0(i, new pk8((String) obj));
                return;
        }
    }
}
