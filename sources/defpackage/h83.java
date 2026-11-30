package defpackage;
public final class h83 extends jx2 {
    public Object a;
    public int b;
    public final i83 c;

    public h83(i83 i83Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = i83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
