package defpackage;
public final class tf4 extends ix2 {
    public vf4 a;
    public bf4 b;
    public boolean c;
    public Object d;
    public final vf4 e;
    public int f;

    public tf4(vf4 vf4Var, ix2 ix2Var) {
        super(ix2Var);
        this.e = vf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
