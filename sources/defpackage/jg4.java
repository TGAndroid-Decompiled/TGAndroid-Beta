package defpackage;
public final class jg4 extends cz2 {
    public lg4 a;
    public sf4 b;
    public boolean c;
    public Object d;
    public final lg4 e;
    public int f;

    public jg4(lg4 lg4Var, cz2 cz2Var) {
        super(cz2Var);
        this.e = lg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
