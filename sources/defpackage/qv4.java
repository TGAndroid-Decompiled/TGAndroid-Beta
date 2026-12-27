package defpackage;
public final class qv4 extends q13 {
    public mv4 a;
    public Object b;
    public int c;
    public final mv4 d;
    public Object e;

    public qv4(mv4 mv4Var, p13 p13Var) {
        super(p13Var);
        this.d = mv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
