package defpackage;
public final class up3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final qmc c;

    public up3(qmc qmcVar, String str) {
        this.c = qmcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                qmcVar.a(str);
                return;
            default:
                bm.f3(new j09(qmcVar, s79.c(str, bm.M(240.0f), o74.M, 0.75f, null), (byte) 19));
                return;
        }
    }

    public up3(String str, qmc qmcVar) {
        this.b = str;
        this.c = qmcVar;
    }
}
