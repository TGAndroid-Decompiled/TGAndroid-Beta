package defpackage;
public final class qea extends ix2 {
    public Object a;
    public final rea b;
    public int c;

    public qea(rea reaVar, ix2 ix2Var) {
        super(ix2Var);
        this.b = reaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
