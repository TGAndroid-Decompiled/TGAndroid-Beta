package defpackage;
public final class tnd extends ur2 {
    public final byte f;
    public final wr2 h;

    public tnd(wr2 wr2Var, byte b) {
        super(wr2Var, (char) 0);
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
                return new sod(wr2Var, i);
            default:
                Object[] objArr2 = wr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
