package defpackage;
public final class qld extends ur2 {
    public final byte f;
    public final wr2 h;

    public qld(wr2 wr2Var, byte b) {
        super(wr2Var, (byte) 0);
        this.f = b;
        this.h = wr2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        wr2 wr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = wr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new hnd(wr2Var, i);
            default:
                Object[] objArr2 = wr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
