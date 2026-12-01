package defpackage;
public final class tga extends ey2 {
    public Object a;
    public final uga b;
    public int c;

    public tga(uga ugaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = ugaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
