package defpackage;
public final class n16 extends dqb implements hw4 {
    public Object a;
    public final us8 b;
    public final Long c;

    public n16(us8 us8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = us8Var;
        this.c = l;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        n16 n16Var = new n16(this.b, this.c, qz2Var);
        n16Var.a = obj;
        return n16Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        ojc ojcVar = ojc.a;
        ((n16) create((eq7) obj, (qz2) obj2)).invokeSuspend(ojcVar);
        return ojcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        c9f.b(obj);
        eq7 eq7Var = (eq7) this.a;
        eq7Var.getClass();
        eq7Var.d(this.b, this.c);
        return ojc.a;
    }
}
