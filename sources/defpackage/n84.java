package defpackage;
public final class n84 implements ac6, m37 {
    public final byte a;
    public final Object b;
    public final Object c;

    public n84(int i, il8 il8Var, il8 il8Var2) {
        this.a = i;
        this.b = il8Var;
        this.c = il8Var2;
    }

    @Override
    public final void a(u07 u07Var, int i) {
        ((q37) this.b).S(u07Var, i, this.a, (n37) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) obj;
        byte b = this.a;
        hl8Var.e(b);
        hl8Var.A(b, (il8) this.b, (il8) this.c);
    }

    public n84(q37 q37Var, int i, n37 n37Var) {
        this.b = q37Var;
        this.a = i;
        this.c = n37Var;
    }
}
