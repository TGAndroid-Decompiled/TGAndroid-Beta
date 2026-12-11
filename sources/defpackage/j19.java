package defpackage;
public final class j19 implements za4, rkc {
    public final aoa a;

    public j19(aoa aoaVar) {
        this.a = aoaVar;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        aoa aoaVar = this.a;
        aoaVar.j();
        if (num.intValue() == -1) {
            aoaVar.i(new i19(aoaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.o();
    }

    @Override
    public final void I(float f, int i) {
    }
}
