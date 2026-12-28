package defpackage;
public final class gja extends vy2 {
    public Object a;
    public final hja b;
    public int c;

    public gja(hja hjaVar, vy2 vy2Var) {
        super(vy2Var);
        this.b = hjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
