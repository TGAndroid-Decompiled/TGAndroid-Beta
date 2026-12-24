package defpackage;
public final class a26 extends lsb implements ow4 {
    public Object a;
    public final mu8 b;
    public final Long c;

    public a26(mu8 mu8Var, Long l, nz2 nz2Var) {
        super(2, nz2Var);
        this.b = mu8Var;
        this.c = l;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        a26 a26Var = new a26(this.b, this.c, nz2Var);
        a26Var.a = obj;
        return a26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        emc emcVar = emc.a;
        ((a26) create((ir7) obj, (nz2) obj2)).invokeSuspend(emcVar);
        return emcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        jcf.b(obj);
        ir7 ir7Var = (ir7) this.a;
        ir7Var.getClass();
        ir7Var.d(this.b, this.c);
        return emc.a;
    }
}
