package defpackage;
public final class ik7 extends jx2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final kk7 e;
    public int f;

    public ik7(kk7 kk7Var, ix2 ix2Var) {
        super(ix2Var);
        this.e = kk7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
