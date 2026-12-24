package defpackage;
public final class ah4 extends oz2 {
    public ch4 a;
    public jg4 b;
    public boolean c;
    public Object d;
    public final ch4 e;
    public int f;

    public ah4(ch4 ch4Var, oz2 oz2Var) {
        super(oz2Var);
        this.e = ch4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
