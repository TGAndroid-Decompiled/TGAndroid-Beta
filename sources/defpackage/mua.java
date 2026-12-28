package defpackage;
public final class mua extends vy2 {
    public oq7 a;
    public boolean b;
    public Object c;
    public final oua d;
    public int e;

    public mua(oua ouaVar, uy2 uy2Var) {
        super(uy2Var);
        this.d = ouaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
