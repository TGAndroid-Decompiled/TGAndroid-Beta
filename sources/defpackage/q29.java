package defpackage;
public final class q29 implements qb4, tmc {
    public final mpa a;

    public q29(mpa mpaVar) {
        this.a = mpaVar;
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        mpa mpaVar = this.a;
        mpaVar.j();
        if (num.intValue() == -1) {
            mpaVar.i(new p29(mpaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.o();
    }

    @Override
    public final void E(float f, int i) {
    }
}
