package defpackage;
public final class dia extends vy2 {
    public Object a;
    public final eia b;
    public int c;

    public dia(eia eiaVar, vy2 vy2Var) {
        super(vy2Var);
        this.b = eiaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
