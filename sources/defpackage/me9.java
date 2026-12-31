package defpackage;
public final class me9 extends ix2 {
    public on7 a;
    public Object b;
    public final ne9 c;
    public int d;

    public me9(ne9 ne9Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = ne9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
