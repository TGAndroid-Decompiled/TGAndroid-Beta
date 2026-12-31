package defpackage;
public final class f2 extends ix2 {
    public ew9 a;
    public Object b;
    public final fx6 c;
    public int d;

    public f2(fx6 fx6Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = fx6Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.o(null, this);
    }
}
