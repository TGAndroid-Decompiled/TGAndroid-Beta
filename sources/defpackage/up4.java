package defpackage;
public final class up4 extends cz2 {
    public Object a;
    public int b;
    public final vp4 c;
    public Object d;
    public rp4 e;

    public up4(vp4 vp4Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = vp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
