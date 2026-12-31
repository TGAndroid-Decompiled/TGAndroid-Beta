package defpackage;
public final class kma extends ix2 {
    public String a;
    public ima b;
    public Object c;
    public final lma d;
    public int e;

    public kma(lma lmaVar, hx2 hx2Var) {
        super(hx2Var);
        this.d = lmaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
