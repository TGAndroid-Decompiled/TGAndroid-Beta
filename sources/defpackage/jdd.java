package defpackage;
public final class jdd extends sp2 {
    public final byte f;
    public final up2 h;

    public jdd(up2 up2Var, byte b) {
        super(up2Var, (byte) 0);
        this.f = b;
        this.h = up2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        up2 up2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = up2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new afd(up2Var, i);
            default:
                Object[] objArr2 = up2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
