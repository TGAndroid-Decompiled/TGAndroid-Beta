package defpackage;
public final class ee4 extends lx2 {
    public ge4 a;
    public nd4 b;
    public boolean c;
    public Object d;
    public final ge4 e;
    public int f;

    public ee4(ge4 ge4Var, lx2 lx2Var) {
        super(lx2Var);
        this.e = ge4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
