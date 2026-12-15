package defpackage;
public final class k16 extends spb implements ew4 {
    public Object a;
    public final qs8 b;
    public final Long c;

    public k16(qs8 qs8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = qs8Var;
        this.c = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        k16 k16Var = new k16(this.b, this.c, qz2Var);
        k16Var.a = obj;
        return k16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fjc fjcVar = fjc.a;
        ((k16) create((aq7) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        return fjcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        q8f.b(obj);
        aq7 aq7Var = (aq7) this.a;
        aq7Var.getClass();
        aq7Var.d(this.b, this.c);
        return fjc.a;
    }
}
