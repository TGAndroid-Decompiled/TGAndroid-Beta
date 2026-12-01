package defpackage;
public final class by5 extends blb implements gu4 {
    public Object a;
    public final qo8 b;
    public final Long c;

    public by5(qo8 qo8Var, Long l, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = qo8Var;
        this.c = l;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        by5 by5Var = new by5(this.b, this.c, dy2Var);
        by5Var.a = obj;
        return by5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        lec lecVar = lec.a;
        ((by5) create((dn7) obj, (dy2) obj2)).invokeSuspend(lecVar);
        return lecVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        m3f.b(obj);
        dn7 dn7Var = (dn7) this.a;
        dn7Var.getClass();
        dn7Var.d(this.b, this.c);
        return lec.a;
    }
}
