package defpackage;
public final class dwd extends zs2 {
    public final byte f;
    public final bt2 h;

    public dwd(bt2 bt2Var, byte b) {
        super(bt2Var, (byte) 0);
        this.f = b;
        this.h = bt2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        bt2 bt2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = bt2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new rxd(bt2Var, i);
            default:
                Object[] objArr2 = bt2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
