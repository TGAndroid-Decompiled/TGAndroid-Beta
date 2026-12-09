package defpackage;
public final class la3 extends hz2 {
    public Object a;
    public xa3 b;
    public vr2 c;
    public Object d;
    public final xa3 e;
    public int f;

    public la3(xa3 xa3Var, hz2 hz2Var) {
        super(hz2Var);
        this.e = xa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
