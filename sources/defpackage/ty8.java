package defpackage;
public final class ty8 implements ta4, kic {
    public final sla a;

    public ty8(sla slaVar) {
        this.a = slaVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.n();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        sla slaVar = this.a;
        slaVar.j();
        if (num.intValue() == -1) {
            slaVar.i(new uy8(slaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void G(float f, int i) {
    }
}
