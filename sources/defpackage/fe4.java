package defpackage;
public final class fe4 extends gy2 {
    public he4 a;
    public od4 b;
    public boolean c;
    public Object d;
    public final he4 e;
    public int f;

    public fe4(he4 he4Var, gy2 gy2Var) {
        super(gy2Var);
        this.e = he4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
