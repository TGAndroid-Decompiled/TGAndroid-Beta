package defpackage;
public final class ju4 extends w03 {
    public Object a;
    public int b;
    public final bb4 c;
    public bb4 d;
    public eu4 e;
    public s8a f;

    public ju4(bb4 bb4Var, v03 v03Var) {
        super(v03Var);
        this.c = bb4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
