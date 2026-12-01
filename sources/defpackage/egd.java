package defpackage;
public final class egd extends mq2 {
    public final byte f;
    public final oq2 h;

    public egd(oq2 oq2Var, byte b) {
        super(oq2Var, (byte) 0);
        this.f = b;
        this.h = oq2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        oq2 oq2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = oq2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new vhd(oq2Var, i);
            default:
                Object[] objArr2 = oq2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
