package defpackage;
public final class a85 implements Runnable {
    public final byte a;
    public final jmc b;
    public final Exception c;

    public a85(jmc jmcVar, Exception exc, byte b) {
        this.a = b;
        this.b = jmcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                jmcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                jmcVar.a(null, str);
                return;
            case 2:
                jmcVar.a(null, exc.getMessage());
                return;
            default:
                jmcVar.a(null, exc.getMessage());
                return;
        }
    }
}
