package defpackage;
public final class ta3 extends rz2 {
    public Object a;
    public int b;
    public final ua3 c;

    public ta3(ua3 ua3Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = ua3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
