package defpackage;
public final class qr4 extends xy2 {
    public rr4 a;
    public Object b;
    public Object c;
    public final rr4 d;
    public int e;

    public qr4(rr4 rr4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = rr4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
