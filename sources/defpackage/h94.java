package defpackage;
public final class h94 implements pe6, p57 {
    public final byte a;
    public final Object b;
    public final Object c;

    public h94(int i, to8 to8Var, to8 to8Var2) {
        this.a = i;
        this.b = to8Var;
        this.c = to8Var2;
    }

    @Override
    public final void a(x27 x27Var, int i) {
        ((t57) this.b).S(x27Var, i, this.a, (q57) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        so8 so8Var = (so8) obj;
        byte b = this.a;
        so8Var.h(b);
        so8Var.A(b, (to8) this.b, (to8) this.c);
    }

    public h94(t57 t57Var, int i, q57 q57Var) {
        this.b = t57Var;
        this.a = i;
        this.c = q57Var;
    }
}
