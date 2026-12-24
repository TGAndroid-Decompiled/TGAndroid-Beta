package defpackage;
public final class kd3 extends y13 {
    public td3 a;
    public int b;
    public Object c;
    public final td3 d;
    public int e;

    public kd3(td3 td3Var, y13 y13Var) {
        super(y13Var);
        this.d = td3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(this);
    }
}
