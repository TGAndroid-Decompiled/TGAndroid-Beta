package defpackage;
public final class hc9 extends jx2 {
    public hl7 a;
    public Object b;
    public final ic9 c;
    public int d;

    public hc9(ic9 ic9Var, jx2 jx2Var) {
        super(jx2Var);
        this.c = ic9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
