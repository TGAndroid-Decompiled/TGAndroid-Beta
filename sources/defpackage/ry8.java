package defpackage;
public final class ry8 implements sa4, jic {
    public final qla a;

    public ry8(qla qlaVar) {
        this.a = qlaVar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.l();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        qla qlaVar = this.a;
        qlaVar.i();
        if (num.intValue() == -1) {
            qlaVar.h(new sy8(qlaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void G(float f, int i) {
    }
}
