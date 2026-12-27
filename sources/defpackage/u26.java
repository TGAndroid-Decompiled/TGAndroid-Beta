package defpackage;
public final class u26 extends q13 {
    public Object a;
    public Object b;
    public final wph c;
    public int d;

    public u26(wph wphVar, q13 q13Var) {
        super(q13Var);
        this.c = wphVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
