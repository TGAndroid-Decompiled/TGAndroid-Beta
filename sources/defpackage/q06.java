package defpackage;
public final class q06 extends lob implements tv4 {
    public Object a;
    public final as8 b;
    public final Long c;

    public q06(as8 as8Var, Long l, gz2 gz2Var) {
        super(2, gz2Var);
        this.b = as8Var;
        this.c = l;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        q06 q06Var = new q06(this.b, this.c, gz2Var);
        q06Var.a = obj;
        return q06Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        whc whcVar = whc.a;
        ((q06) create((rp7) obj, (gz2) obj2)).invokeSuspend(whcVar);
        return whcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        f7f.b(obj);
        rp7 rp7Var = (rp7) this.a;
        rp7Var.getClass();
        rp7Var.d(this.b, this.c);
        return whc.a;
    }
}
