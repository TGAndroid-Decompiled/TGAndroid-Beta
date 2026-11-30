package defpackage;
public final class dx5 extends vjb implements kt4 {
    public Object a;
    public final kn8 b;
    public final Long c;

    public dx5(kn8 kn8Var, Long l, kx2 kx2Var) {
        super(2, kx2Var);
        this.b = kn8Var;
        this.c = l;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        dx5 dx5Var = new dx5(this.b, this.c, kx2Var);
        dx5Var.a = obj;
        return dx5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        edc edcVar = edc.a;
        ((dx5) create((dm7) obj, (kx2) obj2)).invokeSuspend(edcVar);
        return edcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        e2f.b(obj);
        dm7 dm7Var = (dm7) this.a;
        dm7Var.getClass();
        dm7Var.d(this.b, this.c);
        return edc.a;
    }
}
