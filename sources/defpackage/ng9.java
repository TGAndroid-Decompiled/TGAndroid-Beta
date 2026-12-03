package defpackage;
public final class ng9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final qic c;

    public ng9(c3b c3bVar, boolean[] zArr, qic qicVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = qicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && qicVar != null) {
                    zArr[0] = true;
                    qicVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && qicVar != null) {
                    zArr[0] = true;
                    qicVar.a(Boolean.TRUE);
                }
                pl.f3(new sk6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && qicVar != null) {
                    qicVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public ng9(byte b, qic qicVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = qicVar;
    }
}
