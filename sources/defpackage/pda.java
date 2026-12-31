package defpackage;
public final class pda extends ix2 {
    public Object a;
    public final qda b;
    public int c;

    public pda(qda qdaVar, ix2 ix2Var) {
        super(ix2Var);
        this.b = qdaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
