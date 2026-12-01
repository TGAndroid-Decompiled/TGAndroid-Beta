package defpackage;
public final class r74 implements fb6, r27 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r74(int i, sk8 sk8Var, sk8 sk8Var2) {
        this.a = i;
        this.b = sk8Var;
        this.c = sk8Var2;
    }

    @Override
    public final void a(a07 a07Var, int i) {
        ((v27) this.b).S(a07Var, i, this.a, (s27) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        rk8 rk8Var = (rk8) obj;
        byte b = this.a;
        rk8Var.e(b);
        rk8Var.A(b, (sk8) this.b, (sk8) this.c);
    }

    public r74(v27 v27Var, int i, s27 s27Var) {
        this.b = v27Var;
        this.a = i;
        this.c = s27Var;
    }
}
