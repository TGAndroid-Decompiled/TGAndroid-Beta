package defpackage;
public final class ha3 extends hz2 {
    public Object a;
    public int b;
    public final ia3 c;

    public ha3(ia3 ia3Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = ia3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
