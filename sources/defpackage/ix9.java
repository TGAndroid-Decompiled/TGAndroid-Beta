package defpackage;
public final class ix9 extends xy2 {
    public hea a;
    public zn7 b;
    public Object c;
    public final hea d;
    public int e;

    public ix9(hea heaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = heaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.D(this);
    }
}
