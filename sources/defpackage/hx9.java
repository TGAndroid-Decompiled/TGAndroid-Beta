package defpackage;
public final class hx9 extends xy2 {
    public gea a;
    public yn7 b;
    public Object c;
    public final gea d;
    public int e;

    public hx9(gea geaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = geaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.D(this);
    }
}
