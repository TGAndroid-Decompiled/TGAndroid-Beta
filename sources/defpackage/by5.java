package defpackage;
public final class by5 extends xkb implements gu4 {
    public Object a;
    public final mo8 b;
    public final Long c;

    public by5(mo8 mo8Var, Long l, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = mo8Var;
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
        gec gecVar = gec.a;
        ((by5) create((cn7) obj, (dy2) obj2)).invokeSuspend(gecVar);
        return gecVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        i3f.b(obj);
        cn7 cn7Var = (cn7) this.a;
        cn7Var.getClass();
        cn7Var.d(this.b, this.c);
        return gec.a;
    }
}
