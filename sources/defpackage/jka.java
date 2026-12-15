package defpackage;
public final class jka extends rz2 {
    public Object a;
    public final kka b;
    public int c;

    public jka(kka kkaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = kkaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
