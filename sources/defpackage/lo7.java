package defpackage;
public final class lo7 extends ez2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final no7 e;
    public int f;

    public lo7(no7 no7Var, dz2 dz2Var) {
        super(dz2Var);
        this.e = no7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
