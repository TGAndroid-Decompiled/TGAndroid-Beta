package defpackage;
public final class sy5 extends ajb implements vu4 {
    public Object a;
    public final hp8 b;
    public final Long c;

    public sy5(hp8 hp8Var, Long l, hx2 hx2Var) {
        super(2, hx2Var);
        this.b = hp8Var;
        this.c = l;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        sy5 sy5Var = new sy5(this.b, this.c, hx2Var);
        sy5Var.a = obj;
        return sy5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fgf fgfVar = fgf.a;
        ((sy5) create((in7) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        return fgfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        x7i.b(obj);
        in7 in7Var = (in7) this.a;
        in7Var.getClass();
        in7Var.d(this.b, this.c);
        return fgf.a;
    }
}
