package defpackage;
public final class nv4 extends q13 {
    public ov4 a;
    public Object b;
    public Object c;
    public final ov4 d;
    public int e;

    public nv4(ov4 ov4Var, p13 p13Var) {
        super(p13Var);
        this.d = ov4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
