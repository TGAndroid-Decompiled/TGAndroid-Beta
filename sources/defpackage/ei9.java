package defpackage;
public final class ei9 extends vy2 {
    public oq7 a;
    public Object b;
    public final fi9 c;
    public int d;

    public ei9(fi9 fi9Var, vy2 vy2Var) {
        super(vy2Var);
        this.c = fi9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
