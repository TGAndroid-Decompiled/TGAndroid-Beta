package defpackage;
public final class nc4 implements yj6, lb7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nc4(int i, qv8 qv8Var, qv8 qv8Var2) {
        this.a = i;
        this.b = qv8Var;
        this.c = qv8Var2;
    }

    @Override
    public final void a(v87 v87Var, int i) {
        ((pb7) this.b).S(v87Var, i, this.a, (mb7) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        pv8 pv8Var = (pv8) obj;
        byte b = this.a;
        pv8Var.f(b);
        pv8Var.B(b, (qv8) this.b, (qv8) this.c);
    }

    public nc4(pb7 pb7Var, int i, mb7 mb7Var) {
        this.b = pb7Var;
        this.a = i;
        this.c = mb7Var;
    }
}
