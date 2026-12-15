package defpackage;
public final class k94 implements se6, t57 {
    public final byte a;
    public final Object b;
    public final Object c;

    public k94(int i, xo8 xo8Var, xo8 xo8Var2) {
        this.a = i;
        this.b = xo8Var;
        this.c = xo8Var2;
    }

    @Override
    public final void a(b37 b37Var, int i) {
        ((x57) this.b).S(b37Var, i, this.a, (u57) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        wo8 wo8Var = (wo8) obj;
        byte b = this.a;
        wo8Var.h(b);
        wo8Var.A(b, (xo8) this.b, (xo8) this.c);
    }

    public k94(x57 x57Var, int i, u57 u57Var) {
        this.b = x57Var;
        this.a = i;
        this.c = u57Var;
    }
}
