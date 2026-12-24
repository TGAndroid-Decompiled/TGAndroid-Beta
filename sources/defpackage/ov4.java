package defpackage;
public final class ov4 extends y13 {
    public Object a;
    public int b;
    public final aj4 c;
    public aj4 d;
    public jv4 e;
    public gaa f;

    public ov4(aj4 aj4Var, x13 x13Var) {
        super(x13Var);
        this.c = aj4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
