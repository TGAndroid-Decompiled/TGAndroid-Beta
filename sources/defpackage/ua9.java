package defpackage;
public final class ua9 implements ag4, khe {
    public final uya a;

    public ua9(uya uyaVar) {
        this.a = uyaVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.a.o();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        uya uyaVar = this.a;
        uyaVar.j();
        if (num.intValue() == -1) {
            uyaVar.i(new ta9(uyaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void e0(float f, int i) {
    }
}
