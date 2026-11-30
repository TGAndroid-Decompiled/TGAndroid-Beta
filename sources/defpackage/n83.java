package defpackage;
public final class n83 extends lx2 {
    public a93 a;
    public jm7 b;
    public Object c;
    public final a93 d;
    public int e;

    public n83(a93 a93Var, lx2 lx2Var) {
        super(lx2Var);
        this.d = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
