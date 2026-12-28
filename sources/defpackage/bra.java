package defpackage;
public final class bra extends vy2 {
    public cra a;
    public Object b;
    public final cra c;
    public int d;

    public bra(cra craVar, vy2 vy2Var) {
        super(vy2Var);
        this.c = craVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
