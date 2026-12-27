package defpackage;
public final class mc3 extends q13 {
    public ira a;
    public Object b;
    public final ira c;
    public int d;

    public mc3(ira iraVar, q13 q13Var) {
        super(q13Var);
        this.c = iraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.h(this);
    }
}
