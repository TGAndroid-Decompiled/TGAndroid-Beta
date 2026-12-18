package defpackage;
public final class u66 extends gyb implements l05 {
    public Object a;
    public final nz8 b;
    public final Long c;

    public u66(nz8 nz8Var, Long l, v03 v03Var) {
        super(2, v03Var);
        this.b = nz8Var;
        this.c = l;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        u66 u66Var = new u66(this.b, this.c, v03Var);
        u66Var.a = obj;
        return u66Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fsc fscVar = fsc.a;
        ((u66) create((fw7) obj, (v03) obj2)).invokeSuspend(fscVar);
        return fscVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        wjf.b(obj);
        fw7 fw7Var = (fw7) this.a;
        fw7Var.getClass();
        fw7Var.d(this.b, this.c);
        return fsc.a;
    }
}
