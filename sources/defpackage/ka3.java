package defpackage;
public final class ka3 extends hz2 {
    public xa3 a;
    public xp7 b;
    public Object c;
    public final xa3 d;
    public int e;

    public ka3(xa3 xa3Var, hz2 hz2Var) {
        super(hz2Var);
        this.d = xa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
