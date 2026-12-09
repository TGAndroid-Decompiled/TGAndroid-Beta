package defpackage;
public final class kq4 extends hz2 {
    public Object a;
    public int b;
    public final i37 c;
    public hq4 d;

    public kq4(i37 i37Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = i37Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
