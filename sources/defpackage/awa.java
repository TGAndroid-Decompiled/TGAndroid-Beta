package defpackage;
public final class awa extends rz2 {
    public kq7 a;
    public boolean b;
    public Object c;
    public final cwa d;
    public int e;

    public awa(cwa cwaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = cwaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
