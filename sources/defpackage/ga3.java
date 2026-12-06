package defpackage;
public final class ga3 extends cz2 {
    public Object a;
    public sa3 b;
    public qr2 c;
    public Object d;
    public final sa3 e;
    public int f;

    public ga3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.e = sa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
