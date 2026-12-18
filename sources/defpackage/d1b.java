package defpackage;
public final class d1b extends w03 {
    public String a;
    public b1b b;
    public Object c;
    public final e1b d;
    public int e;

    public d1b(e1b e1bVar, v03 v03Var) {
        super(v03Var);
        this.d = e1bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
