package defpackage;
public final class vd5 implements Runnable {
    public final byte a;
    public final jhe b;
    public final Exception c;

    public vd5(jhe jheVar, Exception exc, byte b) {
        this.a = b;
        this.b = jheVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                jheVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                jheVar.a(null, str);
                return;
            case 2:
                jheVar.a(null, exc.getMessage());
                return;
            default:
                jheVar.a(null, exc.getMessage());
                return;
        }
    }
}
