package defpackage;
public final class hu9 extends jx2 {
    public hba a;
    public hl7 b;
    public Object c;
    public final hba d;
    public int e;

    public hu9(hba hbaVar, jx2 jx2Var) {
        super(jx2Var);
        this.d = hbaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.F(this);
    }
}
