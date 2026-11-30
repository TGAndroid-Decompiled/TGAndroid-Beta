package defpackage;
public final class bfd extends tp2 {
    public final byte f;
    public final vp2 h;

    public bfd(vp2 vp2Var, byte b) {
        super(vp2Var, (byte) 0);
        this.f = b;
        this.h = vp2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        vp2 vp2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = vp2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new sgd(vp2Var, i);
            default:
                Object[] objArr2 = vp2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
