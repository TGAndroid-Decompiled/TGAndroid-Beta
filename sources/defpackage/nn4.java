package defpackage;
public final class nn4 extends jx2 {
    public Object a;
    public int b;
    public final on4 c;
    public Object d;
    public kn4 e;

    public nn4(on4 on4Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = on4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
