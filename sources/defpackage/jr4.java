package defpackage;
public final class jr4 extends xy2 {
    public Object a;
    public int b;
    public final kr4 c;
    public Object d;
    public gr4 e;

    public jr4(kr4 kr4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = kr4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
