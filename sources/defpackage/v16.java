package defpackage;
public final class v16 extends w03 {
    public Object a;
    public Object b;
    public final e4g c;
    public int d;

    public v16(e4g e4gVar, w03 w03Var) {
        super(w03Var);
        this.c = e4gVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
