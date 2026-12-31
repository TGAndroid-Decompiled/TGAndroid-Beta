package defpackage;
public final class mfa extends ix2 {
    public Object a;
    public final nfa b;
    public int c;

    public mfa(nfa nfaVar, ix2 ix2Var) {
        super(ix2Var);
        this.b = nfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
