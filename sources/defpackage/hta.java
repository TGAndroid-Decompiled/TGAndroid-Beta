package defpackage;
public final class hta extends rz2 {
    public String a;
    public fta b;
    public Object c;
    public final ita d;
    public int e;

    public hta(ita itaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = itaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
