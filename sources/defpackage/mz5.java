package defpackage;
public final class mz5 extends pnb implements ov4 {
    public Object a;
    public final vq8 b;
    public final Long c;

    public mz5(vq8 vq8Var, Long l, bz2 bz2Var) {
        super(2, bz2Var);
        this.b = vq8Var;
        this.c = l;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        mz5 mz5Var = new mz5(this.b, this.c, bz2Var);
        mz5Var.a = obj;
        return mz5Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        chc chcVar = chc.a;
        ((mz5) create((ko7) obj, (bz2) obj2)).invokeSuspend(chcVar);
        return chcVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        i6f.b(obj);
        ko7 ko7Var = (ko7) this.a;
        ko7Var.getClass();
        ko7Var.d(this.b, this.c);
        return chc.a;
    }
}
