package defpackage;
public final class l09 implements wa4, gkc {
    public final mna a;

    public l09(mna mnaVar) {
        this.a = mnaVar;
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        mna mnaVar = this.a;
        mnaVar.j();
        if (num.intValue() == -1) {
            mnaVar.i(new k09(mnaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.o();
    }

    @Override
    public final void J(float f, int i) {
    }
}
