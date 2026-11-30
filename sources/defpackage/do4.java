package defpackage;
public final class do4 extends lx2 {
    public Object a;
    public int b;
    public final wn4 c;
    public zn4 d;

    public do4(wn4 wn4Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = wn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
