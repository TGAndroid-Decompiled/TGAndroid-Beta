package defpackage;
public final class d85 implements Runnable {
    public final byte a;
    public final smc b;
    public final Exception c;

    public d85(smc smcVar, Exception exc, byte b) {
        this.a = b;
        this.b = smcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                smcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                smcVar.a(null, str);
                return;
            case 2:
                smcVar.a(null, exc.getMessage());
                return;
            default:
                smcVar.a(null, exc.getMessage());
                return;
        }
    }
}
