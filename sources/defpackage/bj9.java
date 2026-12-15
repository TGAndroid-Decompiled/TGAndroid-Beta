package defpackage;
public final class bj9 extends rz2 {
    public mq7 a;
    public Object b;
    public final cj9 c;
    public int d;

    public bj9(cj9 cj9Var, rz2 rz2Var) {
        super(rz2Var);
        this.c = cj9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
