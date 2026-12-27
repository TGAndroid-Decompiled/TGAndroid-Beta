package defpackage;
public final class j2b extends q13 {
    public String a;
    public h2b b;
    public Object c;
    public final k2b d;
    public int e;

    public j2b(k2b k2bVar, p13 p13Var) {
        super(p13Var);
        this.d = k2bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
