package defpackage;
public final class e1e extends cu2 {
    public final byte f;
    public final eu2 h;

    public e1e(eu2 eu2Var, byte b) {
        super(eu2Var, (char) 0);
        this.f = b;
        this.h = eu2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        eu2 eu2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = eu2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new c2e(eu2Var, i);
            default:
                Object[] objArr2 = eu2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
