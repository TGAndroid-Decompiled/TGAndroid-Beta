package defpackage;
public final class me implements nd {
    public final byte a;
    public final fkc b;
    public final boolean[] c;

    public me(byte b, fkc fkcVar, boolean[] zArr) {
        this.a = b;
        this.b = fkcVar;
        this.c = zArr;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                fkcVar.a(Boolean.TRUE);
                zArr[0] = true;
                qdVar.dismiss();
                return;
        }
    }
}
