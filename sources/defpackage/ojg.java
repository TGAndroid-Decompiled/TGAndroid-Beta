package defpackage;
public final class ojg extends qp2 {
    public final byte f;
    public final sp2 h;

    public ojg(sp2 sp2Var, byte b) {
        super(sp2Var, (byte) 0);
        this.f = b;
        this.h = sp2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        sp2 sp2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = sp2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new clg(sp2Var, i);
            default:
                Object[] objArr2 = sp2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
