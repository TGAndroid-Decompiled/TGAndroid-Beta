package defpackage;
public final class ov8 implements b94, afc {
    public final pia a;

    public ov8(pia piaVar) {
        this.a = piaVar;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        pia piaVar = this.a;
        piaVar.i();
        if (num.intValue() == -1) {
            piaVar.h(new pv8(piaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.a.l();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
