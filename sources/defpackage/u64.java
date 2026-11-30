package defpackage;
public final class u64 implements e96, s07 {
    public final byte a;
    public final Object b;
    public final Object c;

    public u64(int i, ei8 ei8Var, ei8 ei8Var2) {
        this.a = i;
        this.b = ei8Var;
        this.c = ei8Var2;
    }

    @Override
    public final void a(by6 by6Var, int i) {
        ((w07) this.b).S(by6Var, i, this.a, (t07) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        di8 di8Var = (di8) obj;
        byte b = this.a;
        di8Var.f(b);
        di8Var.A(b, (ei8) this.b, (ei8) this.c);
    }

    public u64(w07 w07Var, int i, t07 t07Var) {
        this.b = w07Var;
        this.a = i;
        this.c = t07Var;
    }
}
