package defpackage;
public final class gp4 extends ix2 {
    public Object a;
    public int b;
    public final nw3 c;
    public dp4 d;

    public gp4(nw3 nw3Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = nw3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.o(null, this);
    }
}
