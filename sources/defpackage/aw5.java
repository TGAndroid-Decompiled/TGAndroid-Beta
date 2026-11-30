package defpackage;
public final class aw5 extends oib implements ft4 {
    public Object a;
    public final bm8 b;
    public final Long c;

    public aw5(bm8 bm8Var, Long l, ix2 ix2Var) {
        super(2, ix2Var);
        this.b = bm8Var;
        this.c = l;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        aw5 aw5Var = new aw5(this.b, this.c, ix2Var);
        aw5Var.a = obj;
        return aw5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        xbc xbcVar = xbc.a;
        ((aw5) create((bl7) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        return xbcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        bl7 bl7Var = (bl7) this.a;
        bl7Var.getClass();
        bl7Var.d(this.b, this.c);
        return xbc.a;
    }
}
