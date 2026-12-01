package defpackage;
public final class jm7 extends ey2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final lm7 e;
    public int f;

    public jm7(lm7 lm7Var, dy2 dy2Var) {
        super(dy2Var);
        this.e = lm7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
