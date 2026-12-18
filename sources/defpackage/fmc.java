package defpackage;
public final class fmc implements Runnable {
    public final byte a;
    public final rvc b;
    public final String c;

    public fmc(rvc rvcVar, String str, byte b) {
        this.a = b;
        this.b = rvcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                rvcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                rvcVar.a(null, str);
                return;
            case 2:
                rvcVar.a(null, str);
                return;
            default:
                rvcVar.a(null, str);
                return;
        }
    }
}
