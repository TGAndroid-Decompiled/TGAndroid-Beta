package defpackage;
public final class t95 implements Runnable {
    public final byte a;
    public final nbf b;
    public final Exception c;

    public t95(nbf nbfVar, Exception exc, byte b) {
        this.a = b;
        this.b = nbfVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                nbfVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                nbfVar.a(null, str);
                return;
            case 2:
                nbfVar.a(null, exc.getMessage());
                return;
            default:
                nbfVar.a(null, exc.getMessage());
                return;
        }
    }
}
