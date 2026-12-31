package defpackage;
public final class ama extends ix2 {
    public bma a;
    public Object b;
    public final bma c;
    public int d;

    public ama(bma bmaVar, ix2 ix2Var) {
        super(ix2Var);
        this.c = bmaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
