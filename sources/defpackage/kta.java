package defpackage;
public final class kta extends rz2 {
    public String a;
    public ita b;
    public Object c;
    public final lta d;
    public int e;

    public kta(lta ltaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = ltaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
