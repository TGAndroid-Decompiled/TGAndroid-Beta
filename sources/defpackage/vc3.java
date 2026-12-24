package defpackage;
public final class vc3 extends y13 {
    public Object a;
    public Object b;
    public Object c;
    public fq9 d;
    public td3 e;
    public Object f;
    public final wc3 h;
    public int n;

    public vc3(wc3 wc3Var, y13 y13Var) {
        super(y13Var);
        this.h = wc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
