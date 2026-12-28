package defpackage;
public final class pr4 extends vy2 {
    public qr4 a;
    public Object b;
    public Object c;
    public final qr4 d;
    public int e;

    public pr4(qr4 qr4Var, uy2 uy2Var) {
        super(uy2Var);
        this.d = qr4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
