package defpackage;
public final class moa extends ey2 {
    public noa a;
    public Object b;
    public final noa c;
    public int d;

    public moa(noa noaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = noaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
