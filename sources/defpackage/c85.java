package defpackage;
public final class c85 implements Runnable {
    public final byte a;
    public final qmc b;
    public final Exception c;

    public c85(qmc qmcVar, Exception exc, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                qmcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                qmcVar.a(null, str);
                return;
            case 2:
                qmcVar.a(null, exc.getMessage());
                return;
            default:
                qmcVar.a(null, exc.getMessage());
                return;
        }
    }
}
