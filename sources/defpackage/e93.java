package defpackage;
public final class e93 extends ey2 {
    public Object a;
    public int b;
    public final f93 c;

    public e93(f93 f93Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = f93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
