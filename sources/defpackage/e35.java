package defpackage;
public final class e35 implements Runnable {
    public final byte a;
    public final zec b;
    public final Exception c;

    public e35(zec zecVar, Exception exc, byte b) {
        this.a = b;
        this.b = zecVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                zecVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                zecVar.a(null, str);
                return;
            case 2:
                zecVar.a(null, exc.getMessage());
                return;
            default:
                zecVar.a(null, exc.getMessage());
                return;
        }
    }
}
