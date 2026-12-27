package defpackage;
public final class lsa extends q13 {
    public Object a;
    public final msa b;
    public int c;

    public lsa(msa msaVar, q13 q13Var) {
        super(q13Var);
        this.b = msaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
