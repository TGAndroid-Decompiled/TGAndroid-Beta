package defpackage;
public final class u19 implements ab4, alc {
    public final goa a;

    public u19(goa goaVar) {
        this.a = goaVar;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        goa goaVar = this.a;
        goaVar.j();
        if (num.intValue() == -1) {
            goaVar.i(new t19(goaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.o();
    }

    @Override
    public final void D(float f, int i) {
    }
}
