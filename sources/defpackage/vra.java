package defpackage;
public final class vra extends ez2 {
    public String a;
    public tra b;
    public Object c;
    public final wra d;
    public int e;

    public vra(wra wraVar, dz2 dz2Var) {
        super(dz2Var);
        this.d = wraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
