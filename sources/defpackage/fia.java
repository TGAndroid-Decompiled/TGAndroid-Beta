package defpackage;
public final class fia extends cz2 {
    public Object a;
    public final gia b;
    public int c;

    public fia(gia giaVar, cz2 cz2Var) {
        super(cz2Var);
        this.b = giaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
