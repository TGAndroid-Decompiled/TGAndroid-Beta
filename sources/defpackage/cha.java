package defpackage;
public final class cha extends cz2 {
    public Object a;
    public final dha b;
    public int c;

    public cha(dha dhaVar, cz2 cz2Var) {
        super(cz2Var);
        this.b = dhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
