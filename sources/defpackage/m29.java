package defpackage;
public final class m29 implements nb4, kmc {
    public final ipa a;

    public m29(ipa ipaVar) {
        this.a = ipaVar;
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        ipa ipaVar = this.a;
        ipaVar.j();
        if (num.intValue() == -1) {
            ipaVar.i(new l29(ipaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.o();
    }

    @Override
    public final void F(float f, int i) {
    }
}
