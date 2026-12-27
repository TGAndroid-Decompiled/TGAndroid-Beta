package defpackage;
public final class lkf extends ut2 {
    public final byte f;
    public final wt2 h;

    public lkf(wt2 wt2Var, byte b) {
        super(wt2Var, (char) 0);
        this.f = b;
        this.h = wt2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        wt2 wt2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = wt2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new jlf(wt2Var, i);
            default:
                Object[] objArr2 = wt2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
