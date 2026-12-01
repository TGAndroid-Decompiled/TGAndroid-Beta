package defpackage;
public final class ufa extends ey2 {
    public Object a;
    public final vfa b;
    public int c;

    public ufa(vfa vfaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = vfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
