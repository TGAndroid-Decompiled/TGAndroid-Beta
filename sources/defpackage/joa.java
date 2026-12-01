package defpackage;
public final class joa extends ey2 {
    public koa a;
    public Object b;
    public final koa c;
    public int d;

    public joa(koa koaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = koaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
