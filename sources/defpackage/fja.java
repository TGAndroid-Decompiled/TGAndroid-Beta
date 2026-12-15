package defpackage;
public final class fja extends rz2 {
    public Object a;
    public final gja b;
    public int c;

    public fja(gja gjaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = gjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
