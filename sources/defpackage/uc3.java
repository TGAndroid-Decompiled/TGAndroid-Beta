package defpackage;
public final class uc3 extends y13 {
    public qra a;
    public Object b;
    public final qra c;
    public int d;

    public uc3(qra qraVar, y13 y13Var) {
        super(y13Var);
        this.c = qraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.o(this);
    }
}
