package defpackage;
public final class k99 implements df4, svc {
    public final mxa a;

    public k99(mxa mxaVar) {
        this.a = mxaVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.o();
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        mxa mxaVar = this.a;
        mxaVar.j();
        if (num.intValue() == -1) {
            mxaVar.i(new j99(mxaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void z0(float f, int i) {
    }
}
