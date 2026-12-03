package defpackage;
public final class jf9 extends yy2 {
    public zn7 a;
    public Object b;
    public final kf9 c;
    public int d;

    public jf9(kf9 kf9Var, yy2 yy2Var) {
        super(yy2Var);
        this.c = kf9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
