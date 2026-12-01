package defpackage;
public final class v83 extends ey2 {
    public sda a;
    public Object b;
    public final sda c;
    public int d;

    public v83(sda sdaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = sdaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
