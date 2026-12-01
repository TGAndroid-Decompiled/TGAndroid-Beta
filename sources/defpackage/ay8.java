package defpackage;
public final class ay8 implements z94, mhc {
    public final bla a;

    public ay8(bla blaVar) {
        this.a = blaVar;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        bla blaVar = this.a;
        blaVar.i();
        if (num.intValue() == -1) {
            blaVar.h(new by8(blaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.l();
    }

    @Override
    public final void D(float f, int i) {
    }
}
