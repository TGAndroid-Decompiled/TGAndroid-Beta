package defpackage;
public final class ldc implements Runnable {
    public final byte a;
    public final qmc b;
    public final String c;

    public ldc(qmc qmcVar, String str, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                qmcVar.a(null, str);
                return;
            case 2:
                qmcVar.a(null, str);
                return;
            default:
                qmcVar.a(null, str);
                return;
        }
    }
}
