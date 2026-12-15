package defpackage;
public final class ita extends rz2 {
    public String a;
    public gta b;
    public Object c;
    public final jta d;
    public int e;

    public ita(jta jtaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = jtaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
