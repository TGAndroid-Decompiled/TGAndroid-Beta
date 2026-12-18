package defpackage;
public final class dc3 extends w03 {
    public Object a;
    public pc3 b;
    public lt2 c;
    public Object d;
    public final pc3 e;
    public int f;

    public dc3(pc3 pc3Var, w03 w03Var) {
        super(w03Var);
        this.e = pc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
