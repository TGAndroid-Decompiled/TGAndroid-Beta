package defpackage;
public final class tea extends lx2 {
    public Object a;
    public final uea b;
    public int c;

    public tea(uea ueaVar, lx2 lx2Var) {
        super(lx2Var);
        this.b = ueaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
