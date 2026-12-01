package defpackage;
public final class rw9 extends ey2 {
    public rda a;
    public jn7 b;
    public Object c;
    public final rda d;
    public int e;

    public rw9(rda rdaVar, ey2 ey2Var) {
        super(ey2Var);
        this.d = rdaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.E(this);
    }
}
