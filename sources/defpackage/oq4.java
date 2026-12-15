package defpackage;
public final class oq4 extends rz2 {
    public Object a;
    public int b;
    public final pq4 c;
    public Object d;
    public lq4 e;

    public oq4(pq4 pq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = pq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
