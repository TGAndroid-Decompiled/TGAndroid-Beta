package defpackage;
public final class u5b extends y13 {
    public wx7 a;
    public boolean b;
    public Object c;
    public final w5b d;
    public int e;

    public u5b(w5b w5bVar, x13 x13Var) {
        super(x13Var);
        this.d = w5bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
