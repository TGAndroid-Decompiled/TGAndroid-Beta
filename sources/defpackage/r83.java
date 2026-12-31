package defpackage;
public final class r83 extends ix2 {
    public a93 a;
    public int b;
    public Object c;
    public final a93 d;
    public int e;

    public r83(a93 a93Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(this);
    }
}
