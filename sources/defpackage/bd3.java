package defpackage;
public final class bd3 extends w13 {
    public Object a;
    public int b;
    public final cd3 c;

    public bd3(cd3 cd3Var, v13 v13Var) {
        super(v13Var);
        this.c = cd3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
