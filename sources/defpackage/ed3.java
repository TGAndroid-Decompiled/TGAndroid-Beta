package defpackage;
public final class ed3 extends w13 {
    public rd3 a;
    public ix7 b;
    public Object c;
    public final rd3 d;
    public int e;

    public ed3(rd3 rd3Var, w13 w13Var) {
        super(w13Var);
        this.d = rd3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
