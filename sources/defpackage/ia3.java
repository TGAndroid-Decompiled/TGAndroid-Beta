package defpackage;
public final class ia3 extends ez2 {
    public va3 a;
    public kp7 b;
    public Object c;
    public final va3 d;
    public int e;

    public ia3(va3 va3Var, ez2 ez2Var) {
        super(ez2Var);
        this.d = va3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
