package defpackage;
public final class ow9 extends ey2 {
    public oda a;
    public in7 b;
    public Object c;
    public final oda d;
    public int e;

    public ow9(oda odaVar, ey2 ey2Var) {
        super(ey2Var);
        this.d = odaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.E(this);
    }
}
