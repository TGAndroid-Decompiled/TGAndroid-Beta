package defpackage;
public final class tia extends ez2 {
    public Object a;
    public final uia b;
    public int c;

    public tia(uia uiaVar, ez2 ez2Var) {
        super(ez2Var);
        this.b = uiaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
