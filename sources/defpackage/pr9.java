package defpackage;
public final class pr9 extends y13 {
    public wx7 a;
    public Object b;
    public final qr9 c;
    public int d;

    public pr9(qr9 qr9Var, y13 y13Var) {
        super(y13Var);
        this.c = qr9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
