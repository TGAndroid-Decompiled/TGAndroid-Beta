package defpackage;
public final class t93 extends cz2 {
    public zfa a;
    public Object b;
    public final zfa c;
    public int d;

    public t93(zfa zfaVar, cz2 cz2Var) {
        super(cz2Var);
        this.c = zfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
