package defpackage;
public final class hs5 extends gy2 {
    public Object a;
    public Object b;
    public final bnf c;
    public int d;

    public hs5(bnf bnfVar, gy2 gy2Var) {
        super(gy2Var);
        this.c = bnfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.A(null, this);
    }
}
