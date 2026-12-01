package defpackage;
public final class cy5 extends alb implements hu4 {
    public Object a;
    public final po8 b;
    public final Long c;

    public cy5(po8 po8Var, Long l, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = po8Var;
        this.c = l;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        cy5 cy5Var = new cy5(this.b, this.c, dy2Var);
        cy5Var.a = obj;
        return cy5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        jec jecVar = jec.a;
        ((cy5) create((dn7) obj, (dy2) obj2)).invokeSuspend(jecVar);
        return jecVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        l3f.b(obj);
        dn7 dn7Var = (dn7) this.a;
        dn7Var.getClass();
        dn7Var.d(this.b, this.c);
        return jec.a;
    }
}
