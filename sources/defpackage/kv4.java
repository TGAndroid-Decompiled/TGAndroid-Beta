package defpackage;
public final class kv4 extends w13 {
    public Object a;
    public int b;
    public final lv4 c;
    public Object d;
    public hv4 e;

    public kv4(lv4 lv4Var, v13 v13Var) {
        super(v13Var);
        this.c = lv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
