package defpackage;
public final class ku4 extends w03 {
    public Object a;
    public int b;
    public final lu4 c;
    public lu4 d;
    public eu4 e;

    public ku4(lu4 lu4Var, v03 v03Var) {
        super(v03Var);
        this.c = lu4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
