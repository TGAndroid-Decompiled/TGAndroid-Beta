package defpackage;
public final class g6c implements Runnable {
    public final byte a;
    public final kfc b;
    public final String c;

    public g6c(kfc kfcVar, String str, byte b) {
        this.a = b;
        this.b = kfcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                kfcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                kfcVar.a(null, str);
                return;
            case 2:
                kfcVar.a(null, str);
                return;
            default:
                kfcVar.a(null, str);
                return;
        }
    }
}
