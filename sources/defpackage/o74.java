package defpackage;
public final class o74 implements z96, l17 {
    public final byte a;
    public final Object b;
    public final Object c;

    public o74(int i, ni8 ni8Var, ni8 ni8Var2) {
        this.a = i;
        this.b = ni8Var;
        this.c = ni8Var2;
    }

    @Override
    public final void a(uy6 uy6Var, int i) {
        ((p17) this.b).S(uy6Var, i, this.a, (m17) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        mi8 mi8Var = (mi8) obj;
        byte b = this.a;
        mi8Var.f(b);
        mi8Var.A(b, (ni8) this.b, (ni8) this.c);
    }

    public o74(p17 p17Var, int i, m17 m17Var) {
        this.b = p17Var;
        this.a = i;
        this.c = m17Var;
    }
}
