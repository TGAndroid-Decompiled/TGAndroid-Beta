package defpackage;
public final class s74 implements fb6, s27 {
    public final byte a;
    public final Object b;
    public final Object c;

    public s74(int i, qk8 qk8Var, qk8 qk8Var2) {
        this.a = i;
        this.b = qk8Var;
        this.c = qk8Var2;
    }

    @Override
    public final void a(b07 b07Var, int i) {
        ((w27) this.b).S(b07Var, i, this.a, (t27) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        pk8 pk8Var = (pk8) obj;
        byte b = this.a;
        pk8Var.e(b);
        pk8Var.A(b, (qk8) this.b, (qk8) this.c);
    }

    public s74(w27 w27Var, int i, t27 t27Var) {
        this.b = w27Var;
        this.a = i;
        this.c = t27Var;
    }
}
