package defpackage;
public final class by8 implements y94, phc {
    public final cla a;

    public by8(cla claVar) {
        this.a = claVar;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        cla claVar = this.a;
        claVar.i();
        if (num.intValue() == -1) {
            claVar.h(new cy8(claVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.l();
    }

    @Override
    public final void D(float f, int i) {
    }
}
