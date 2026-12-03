package defpackage;
public final class jha extends yy2 {
    public Object a;
    public final kha b;
    public int c;

    public jha(kha khaVar, yy2 yy2Var) {
        super(yy2Var);
        this.b = khaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
