package defpackage;
public final class jd3 extends q13 {
    public xp9 a;
    public Object b;
    public final ld3 c;
    public int d;

    public jd3(ld3 ld3Var, q13 q13Var) {
        super(q13Var);
        this.c = ld3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
