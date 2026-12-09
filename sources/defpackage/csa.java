package defpackage;
public final class csa extends hz2 {
    public String a;
    public asa b;
    public Object c;
    public final dsa d;
    public int e;

    public csa(dsa dsaVar, gz2 gz2Var) {
        super(gz2Var);
        this.d = dsaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
