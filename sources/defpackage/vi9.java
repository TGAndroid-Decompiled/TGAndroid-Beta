package defpackage;
public final class vi9 extends rz2 {
    public gq7 a;
    public Object b;
    public final wi9 c;
    public int d;

    public vi9(wi9 wi9Var, rz2 rz2Var) {
        super(rz2Var);
        this.c = wi9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
