package defpackage;
public final class v83 extends ey2 {
    public oda a;
    public Object b;
    public final oda c;
    public int d;

    public v83(oda odaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = odaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
