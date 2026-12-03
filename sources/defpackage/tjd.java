package defpackage;
public final class tjd extends ar2 {
    public final byte f;
    public final cr2 h;

    public tjd(cr2 cr2Var, byte b) {
        super(cr2Var, (char) 0);
        this.f = b;
        this.h = cr2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        cr2 cr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = cr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new tkd(cr2Var, i);
            default:
                Object[] objArr2 = cr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
