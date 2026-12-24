package defpackage;
public final class fa3 extends oz2 {
    public yja a;
    public Object b;
    public final yja c;
    public int d;

    public fa3(yja yjaVar, oz2 oz2Var) {
        super(oz2Var);
        this.c = yjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.n(this);
    }
}
