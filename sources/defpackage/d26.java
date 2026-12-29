package defpackage;
public final class d26 extends lqb implements lx4 {
    public Object a;
    public final eu8 b;
    public final Long c;

    public d26(eu8 eu8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = eu8Var;
        this.c = l;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        d26 d26Var = new d26(this.b, this.c, wy2Var);
        d26Var.a = obj;
        return d26Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        a8f a8fVar = a8f.a;
        ((d26) create((nr7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        return a8fVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        wzh.b(obj);
        nr7 nr7Var = (nr7) this.a;
        nr7Var.getClass();
        nr7Var.d(this.b, this.c);
        return a8f.a;
    }
}
