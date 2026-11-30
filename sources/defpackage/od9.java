package defpackage;
public final class od9 extends lx2 {
    public jm7 a;
    public Object b;
    public final pd9 c;
    public int d;

    public od9(pd9 pd9Var, lx2 lx2Var) {
        super(lx2Var);
        this.c = pd9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
