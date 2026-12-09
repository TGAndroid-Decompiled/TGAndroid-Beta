package defpackage;
public final class pa3 extends hz2 {
    public xa3 a;
    public t8b b;
    public boolean c;
    public Object d;
    public final xa3 e;
    public int f;

    public pa3(xa3 xa3Var, gz2 gz2Var) {
        super(gz2Var);
        this.e = xa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
