package defpackage;
public final class c36 extends y13 {
    public Object a;
    public Object b;
    public final q6g c;
    public int d;

    public c36(q6g q6gVar, y13 y13Var) {
        super(y13Var);
        this.c = q6gVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
