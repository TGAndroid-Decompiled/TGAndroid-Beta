package defpackage;
public final class se9 extends ey2 {
    public jn7 a;
    public Object b;
    public final te9 c;
    public int d;

    public se9(te9 te9Var, ey2 ey2Var) {
        super(ey2Var);
        this.c = te9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
