package defpackage;
public final class aq4 extends hz2 {
    public Object a;
    public int b;
    public final bq4 c;
    public Object d;
    public xp4 e;

    public aq4(bq4 bq4Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = bq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
