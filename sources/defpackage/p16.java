package defpackage;
public final class p16 extends fqb implements jw4 {
    public Object a;
    public final ws8 b;
    public final Long c;

    public p16(ws8 ws8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = ws8Var;
        this.c = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        p16 p16Var = new p16(this.b, this.c, qz2Var);
        p16Var.a = obj;
        return p16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        qjc qjcVar = qjc.a;
        ((p16) create((gq7) obj, (qz2) obj2)).invokeSuspend(qjcVar);
        return qjcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        gq7 gq7Var = (gq7) this.a;
        gq7Var.getClass();
        gq7Var.d(this.b, this.c);
        return qjc.a;
    }
}
