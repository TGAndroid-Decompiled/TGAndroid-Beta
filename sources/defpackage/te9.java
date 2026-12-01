package defpackage;
public final class te9 extends ey2 {
    public jn7 a;
    public Object b;
    public final ue9 c;
    public int d;

    public te9(ue9 ue9Var, ey2 ey2Var) {
        super(ey2Var);
        this.c = ue9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
