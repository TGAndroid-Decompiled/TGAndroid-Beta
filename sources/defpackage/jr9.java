package defpackage;
public final class jr9 extends q13 {
    public sx7 a;
    public Object b;
    public final kr9 c;
    public int d;

    public jr9(kr9 kr9Var, q13 q13Var) {
        super(q13Var);
        this.c = kr9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
