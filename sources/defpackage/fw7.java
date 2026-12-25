package defpackage;
public final class fw7 extends w13 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final hw7 e;
    public int f;

    public fw7(hw7 hw7Var, v13 v13Var) {
        super(v13Var);
        this.e = hw7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
