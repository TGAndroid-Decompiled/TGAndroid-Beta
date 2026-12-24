package defpackage;
public final class t5b extends y13 {
    public Object a;
    public wx7 b;
    public Object c;
    public final w5b d;
    public int e;

    public t5b(w5b w5bVar, x13 x13Var) {
        super(x13Var);
        this.d = w5bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
