package defpackage;
public final class m16 extends zpb implements gw4 {
    public Object a;
    public final ts8 b;
    public final Long c;

    public m16(ts8 ts8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = ts8Var;
        this.c = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        m16 m16Var = new m16(this.b, this.c, qz2Var);
        m16Var.a = obj;
        return m16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        mjc mjcVar = mjc.a;
        ((m16) create((dq7) obj, (qz2) obj2)).invokeSuspend(mjcVar);
        return mjcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        a9f.b(obj);
        dq7 dq7Var = (dq7) this.a;
        dq7Var.getClass();
        dq7Var.d(this.b, this.c);
        return mjc.a;
    }
}
