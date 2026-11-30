package defpackage;
public final class l83 extends jx2 {
    public Object a;
    public x83 b;
    public eq2 c;
    public Object d;
    public final x83 e;
    public int f;

    public l83(x83 x83Var, jx2 jx2Var) {
        super(jx2Var);
        this.e = x83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
