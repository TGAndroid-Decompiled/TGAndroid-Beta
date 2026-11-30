package defpackage;
public final class kl7 extends lx2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final ml7 e;
    public int f;

    public kl7(ml7 ml7Var, kx2 kx2Var) {
        super(kx2Var);
        this.e = ml7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
