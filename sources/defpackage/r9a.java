package defpackage;
public final class r9a extends q13 {
    public ira a;
    public sx7 b;
    public Object c;
    public final ira d;
    public int e;

    public r9a(ira iraVar, q13 q13Var) {
        super(q13Var);
        this.d = iraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.E(this);
    }
}
