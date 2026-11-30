package defpackage;
public final class kca extends jx2 {
    public Object a;
    public final lca b;
    public int c;

    public kca(lca lcaVar, jx2 jx2Var) {
        super(jx2Var);
        this.b = lcaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
