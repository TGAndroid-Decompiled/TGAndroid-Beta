package defpackage;
public final class noa extends ey2 {
    public ooa a;
    public Object b;
    public final ooa c;
    public int d;

    public noa(ooa ooaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = ooaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
