package defpackage;
public final class o83 extends lx2 {
    public Object a;
    public a93 b;
    public fq2 c;
    public Object d;
    public final a93 e;
    public int f;

    public o83(a93 a93Var, lx2 lx2Var) {
        super(lx2Var);
        this.e = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
