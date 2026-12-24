package defpackage;
public final class rua extends oz2 {
    public sua a;
    public Object b;
    public final sua c;
    public int d;

    public rua(sua suaVar, oz2 oz2Var) {
        super(oz2Var);
        this.c = suaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
