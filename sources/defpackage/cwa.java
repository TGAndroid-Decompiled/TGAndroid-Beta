package defpackage;
public final class cwa extends rz2 {
    public mq7 a;
    public boolean b;
    public Object c;
    public final ewa d;
    public int e;

    public cwa(ewa ewaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = ewaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
