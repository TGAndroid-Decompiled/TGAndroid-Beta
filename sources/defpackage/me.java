package defpackage;
public final class me implements nd {
    public final byte a;
    public final qic b;
    public final boolean[] c;

    public me(byte b, qic qicVar, boolean[] zArr) {
        this.a = b;
        this.b = qicVar;
        this.c = zArr;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                qicVar.a(Boolean.TRUE);
                zArr[0] = true;
                qdVar.dismiss();
                return;
        }
    }
}
