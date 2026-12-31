package defpackage;
public final class ep4 extends ix2 {
    public fp4 a;
    public Object b;
    public Object c;
    public final fp4 d;
    public int e;

    public ep4(fp4 fp4Var, hx2 hx2Var) {
        super(hx2Var);
        this.d = fp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
