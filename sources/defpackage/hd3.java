package defpackage;
public final class hd3 extends y13 {
    public Object a;
    public td3 b;
    public ou2 c;
    public Object d;
    public final td3 e;
    public int f;

    public hd3(td3 td3Var, y13 y13Var) {
        super(y13Var);
        this.e = td3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
