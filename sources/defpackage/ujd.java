package defpackage;
public final class ujd extends zq2 {
    public final byte f;
    public final br2 h;

    public ujd(br2 br2Var, byte b) {
        super(br2Var, (char) 0);
        this.f = b;
        this.h = br2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        br2 br2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = br2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ukd(br2Var, i);
            default:
                Object[] objArr2 = br2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
