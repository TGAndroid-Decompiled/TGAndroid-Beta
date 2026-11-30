package defpackage;
public final class bo4 extends lx2 {
    public co4 a;
    public Object b;
    public Object c;
    public final co4 d;
    public int e;

    public bo4(co4 co4Var, kx2 kx2Var) {
        super(kx2Var);
        this.d = co4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
