package defpackage;
public final class nda extends jx2 {
    public Object a;
    public final oda b;
    public int c;

    public nda(oda odaVar, jx2 jx2Var) {
        super(jx2Var);
        this.b = odaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
