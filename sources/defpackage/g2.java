package defpackage;
public final class g2 extends hz2 {
    public d0a a;
    public Object b;
    public final n19 c;
    public int d;

    public g2(n19 n19Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = n19Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
