package defpackage;
public final class vdd extends pq2 {
    public final byte f;
    public final rq2 h;

    public vdd(rq2 rq2Var, byte b) {
        super(rq2Var, (byte) 0);
        this.f = b;
        this.h = rq2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        rq2 rq2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = rq2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new mfd(rq2Var, i);
            default:
                Object[] objArr2 = rq2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
