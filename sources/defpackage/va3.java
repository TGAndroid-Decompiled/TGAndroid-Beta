package defpackage;
public final class va3 extends hz2 {
    public qg9 a;
    public Object b;
    public final xa3 c;
    public int d;

    public va3(xa3 xa3Var, hz2 hz2Var) {
        super(hz2Var);
        this.c = xa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
