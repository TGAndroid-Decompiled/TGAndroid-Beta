package defpackage;
public final class h49 implements nb4, wpc {
    public final mra a;

    public h49(mra mraVar) {
        this.a = mraVar;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        mra mraVar = this.a;
        mraVar.j();
        if (num.intValue() == -1) {
            mraVar.i(new g49(mraVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.o();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
