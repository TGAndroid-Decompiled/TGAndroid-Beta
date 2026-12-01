package defpackage;
public final class uea extends ey2 {
    public Object a;
    public final vea b;
    public int c;

    public uea(vea veaVar, ey2 ey2Var) {
        super(ey2Var);
        this.b = veaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
