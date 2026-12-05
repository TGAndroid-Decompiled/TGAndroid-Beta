package defpackage;
public final class hz5 extends hnb implements jv4 {
    public Object a;
    public final oq8 b;
    public final Long c;

    public hz5(oq8 oq8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = oq8Var;
        this.c = l;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        hz5 hz5Var = new hz5(this.b, this.c, wy2Var);
        hz5Var.a = obj;
        return hz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        vgc vgcVar = vgc.a;
        ((hz5) create((eo7) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        return vgcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        e6f.b(obj);
        eo7 eo7Var = (eo7) this.a;
        eo7Var.getClass();
        eo7Var.d(this.b, this.c);
        return vgc.a;
    }
}
