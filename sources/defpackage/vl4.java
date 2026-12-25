package defpackage;
public final class vl4 extends w13 {
    public wl4 a;
    public Object b;
    public Object c;
    public hm4 d;
    public Object e;
    public final wl4 f;
    public int h;

    public vl4(wl4 wl4Var, w13 w13Var) {
        super(w13Var);
        this.f = wl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
