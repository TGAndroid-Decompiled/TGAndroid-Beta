package defpackage;
public final class ro4 extends ey2 {
    public Object a;
    public int b;
    public final jl4 c;
    public jl4 d;
    public mo4 e;
    public ax9 f;

    public ro4(jl4 jl4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = jl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
