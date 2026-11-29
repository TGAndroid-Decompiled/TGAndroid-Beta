package defpackage;
public final class dl7 extends gy2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final fl7 e;
    public int f;

    public dl7(fl7 fl7Var, fy2 fy2Var) {
        super(fy2Var);
        this.e = fl7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
