package defpackage;
public final class v83 extends jx2 {
    public va9 a;
    public Object b;
    public final x83 c;
    public int d;

    public v83(x83 x83Var, jx2 jx2Var) {
        super(jx2Var);
        this.c = x83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
