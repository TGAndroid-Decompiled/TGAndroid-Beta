package defpackage;
public final class b29 implements kc4, x7f {
    public final loa a;

    public b29(loa loaVar) {
        this.a = loaVar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.o();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        loa loaVar = this.a;
        loaVar.j();
        if (num.intValue() == -1) {
            loaVar.i(new a29(loaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void a0(float f, int i) {
    }
}
