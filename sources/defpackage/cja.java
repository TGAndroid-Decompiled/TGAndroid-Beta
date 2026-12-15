package defpackage;
public final class cja extends rz2 {
    public Object a;
    public final dja b;
    public int c;

    public cja(dja djaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = djaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
