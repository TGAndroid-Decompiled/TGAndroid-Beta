package defpackage;
public final class b83 extends ix2 {
    public r7g a;
    public Object b;
    public final r7g c;
    public int d;

    public b83(r7g r7gVar, ix2 ix2Var) {
        super(ix2Var);
        this.c = r7gVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.m(this);
    }
}
