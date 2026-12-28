package defpackage;
public final class sag extends fr2 {
    public final byte f;
    public final hr2 h;

    public sag(hr2 hr2Var, byte b) {
        super(hr2Var, (char) 0);
        this.f = b;
        this.h = hr2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        hr2 hr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = hr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new rbg(hr2Var, i);
            default:
                Object[] objArr2 = hr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
