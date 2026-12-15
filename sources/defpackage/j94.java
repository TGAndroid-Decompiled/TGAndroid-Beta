package defpackage;
public final class j94 implements re6, s57 {
    public final byte a;
    public final Object b;
    public final Object c;

    public j94(int i, wo8 wo8Var, wo8 wo8Var2) {
        this.a = i;
        this.b = wo8Var;
        this.c = wo8Var2;
    }

    @Override
    public final void a(a37 a37Var, int i) {
        ((w57) this.b).S(a37Var, i, this.a, (t57) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        vo8 vo8Var = (vo8) obj;
        byte b = this.a;
        vo8Var.h(b);
        vo8Var.A(b, (wo8) this.b, (wo8) this.c);
    }

    public j94(w57 w57Var, int i, t57 t57Var) {
        this.b = w57Var;
        this.a = i;
        this.c = t57Var;
    }
}
