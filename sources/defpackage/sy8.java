package defpackage;
public final class sy8 implements ta4, kic {
    public final rla a;

    public sy8(rla rlaVar) {
        this.a = rlaVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.l();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        rla rlaVar = this.a;
        rlaVar.i();
        if (num.intValue() == -1) {
            rlaVar.h(new ty8(rlaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void G(float f, int i) {
    }
}
