package defpackage;
public final class lua extends vy2 {
    public Object a;
    public oq7 b;
    public Object c;
    public final oua d;
    public int e;

    public lua(oua ouaVar, uy2 uy2Var) {
        super(uy2Var);
        this.d = ouaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
