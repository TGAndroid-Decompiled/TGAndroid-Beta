package defpackage;
public final class uha extends xy2 {
    public Object a;
    public final vha b;
    public int c;

    public uha(vha vhaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = vhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
