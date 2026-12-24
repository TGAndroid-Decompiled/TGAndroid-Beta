package defpackage;
public final class ld3 extends y13 {
    public td3 a;
    public yjb b;
    public boolean c;
    public Object d;
    public final td3 e;
    public int f;

    public ld3(td3 td3Var, x13 x13Var) {
        super(x13Var);
        this.e = td3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
