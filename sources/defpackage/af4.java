package defpackage;
public final class af4 extends ey2 {
    public cf4 a;
    public je4 b;
    public boolean c;
    public Object d;
    public final cf4 e;
    public int f;

    public af4(cf4 cf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.e = cf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
