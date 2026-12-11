package defpackage;
public final class th9 extends ez2 {
    public kp7 a;
    public Object b;
    public final uh9 c;
    public int d;

    public th9(uh9 uh9Var, ez2 ez2Var) {
        super(ez2Var);
        this.c = uh9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
