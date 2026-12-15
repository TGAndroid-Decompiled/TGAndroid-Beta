package defpackage;
public final class dla extends rz2 {
    public Object a;
    public final ela b;
    public int c;

    public dla(ela elaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = elaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
