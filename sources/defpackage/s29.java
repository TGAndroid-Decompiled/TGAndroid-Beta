package defpackage;
public final class s29 implements qb4, wmc {
    public final opa a;

    public s29(opa opaVar) {
        this.a = opaVar;
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        opa opaVar = this.a;
        opaVar.j();
        if (num.intValue() == -1) {
            opaVar.i(new r29(opaVar, (byte) 1), null);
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
