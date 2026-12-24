package defpackage;
public final class mv4 extends y13 {
    public Object a;
    public int b;
    public final nv4 c;
    public Object d;
    public jv4 e;

    public mv4(nv4 nv4Var, x13 x13Var) {
        super(x13Var);
        this.c = nv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
