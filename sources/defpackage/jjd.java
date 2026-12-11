package defpackage;
public final class jjd extends ir2 {
    public final byte f;
    public final kr2 h;

    public jjd(kr2 kr2Var, byte b) {
        super(kr2Var, (byte) 0);
        this.f = b;
        this.h = kr2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        kr2 kr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = kr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new bld(kr2Var, i);
            default:
                Object[] objArr2 = kr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
