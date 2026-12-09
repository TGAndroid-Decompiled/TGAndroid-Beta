package defpackage;
public final class hmd extends jr2 {
    public final byte f;
    public final lr2 h;

    public hmd(lr2 lr2Var, byte b) {
        super(lr2Var, (char) 0);
        this.f = b;
        this.h = lr2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        lr2 lr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = lr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new hnd(lr2Var, i);
            default:
                Object[] objArr2 = lr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
