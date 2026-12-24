package defpackage;
public final class c86 extends i0c implements q15 {
    public Object a;
    public final a19 b;
    public final Long c;

    public c86(a19 a19Var, Long l, x13 x13Var) {
        super(2, x13Var);
        this.b = a19Var;
        this.c = l;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        c86 c86Var = new c86(this.b, this.c, x13Var);
        c86Var.a = obj;
        return c86Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        nuc nucVar = nuc.a;
        ((c86) create((qx7) obj, (x13) obj2)).invokeSuspend(nucVar);
        return nucVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        jmf.b(obj);
        qx7 qx7Var = (qx7) this.a;
        qx7Var.getClass();
        qx7Var.d(this.b, this.c);
        return nuc.a;
    }
}
