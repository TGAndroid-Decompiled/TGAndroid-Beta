package defpackage;
public final class o06 extends hob implements rv4 {
    public Object a;
    public final qr8 b;
    public final Long c;

    public o06(qr8 qr8Var, Long l, dz2 dz2Var) {
        super(2, dz2Var);
        this.b = qr8Var;
        this.c = l;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        o06 o06Var = new o06(this.b, this.c, dz2Var);
        o06Var.a = obj;
        return o06Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        mhc mhcVar = mhc.a;
        ((o06) create((ep7) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        return mhcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        w6f.b(obj);
        ep7 ep7Var = (ep7) this.a;
        ep7Var.getClass();
        ep7Var.d(this.b, this.c);
        return mhc.a;
    }
}
