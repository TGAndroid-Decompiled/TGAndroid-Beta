package defpackage;
public final class lv4 extends q13 {
    public mv4 a;
    public Object b;
    public final mv4 c;
    public int d;

    public lv4(mv4 mv4Var, p13 p13Var) {
        super(p13Var);
        this.c = mv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
