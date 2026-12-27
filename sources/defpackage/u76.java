package defpackage;
public final class u76 extends b0c implements k15 {
    public Object a;
    public final x09 b;
    public final Long c;

    public u76(x09 x09Var, Long l, p13 p13Var) {
        super(2, p13Var);
        this.b = x09Var;
        this.c = l;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        u76 u76Var = new u76(this.b, this.c, p13Var);
        u76Var.a = obj;
        return u76Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        rde rdeVar = rde.a;
        ((u76) create((mx7) obj, (p13) obj2)).invokeSuspend(rdeVar);
        return rdeVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        q5h.b(obj);
        mx7 mx7Var = (mx7) this.a;
        mx7Var.getClass();
        mx7Var.d(this.b, this.c);
        return rde.a;
    }
}
