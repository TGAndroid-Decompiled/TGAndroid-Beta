package defpackage;
public final class s39 implements lc4, obf {
    public final eqa a;

    public s39(eqa eqaVar) {
        this.a = eqaVar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.o();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        eqa eqaVar = this.a;
        eqaVar.j();
        if (num.intValue() == -1) {
            eqaVar.i(new r39(eqaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void V(float f, int i) {
    }
}
