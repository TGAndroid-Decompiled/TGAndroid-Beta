package defpackage;
public final class p29 implements pb4, rmc {
    public final lpa a;

    public p29(lpa lpaVar) {
        this.a = lpaVar;
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        lpa lpaVar = this.a;
        lpaVar.j();
        if (num.intValue() == -1) {
            lpaVar.i(new o29(lpaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.o();
    }

    @Override
    public final void E(float f, int i) {
    }
}
