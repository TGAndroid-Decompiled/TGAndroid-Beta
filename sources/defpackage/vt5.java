package defpackage;
public final class vt5 extends ix2 {
    public Object a;
    public Object b;
    public final fk7 c;
    public int d;

    public vt5(fk7 fk7Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = fk7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
