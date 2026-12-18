package defpackage;
public final class tc5 implements Runnable {
    public final byte a;
    public final rvc b;
    public final Exception c;

    public tc5(rvc rvcVar, Exception exc, byte b) {
        this.a = b;
        this.b = rvcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                rvcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                rvcVar.a(null, str);
                return;
            case 2:
                rvcVar.a(null, exc.getMessage());
                return;
            default:
                rvcVar.a(null, exc.getMessage());
                return;
        }
    }
}
