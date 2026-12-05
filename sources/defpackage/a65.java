package defpackage;
public final class a65 implements Runnable {
    public final byte a;
    public final yjc b;
    public final Exception c;

    public a65(yjc yjcVar, Exception exc, byte b) {
        this.a = b;
        this.b = yjcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                yjcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                yjcVar.a(null, str);
                return;
            case 2:
                yjcVar.a(null, exc.getMessage());
                return;
            default:
                yjcVar.a(null, exc.getMessage());
                return;
        }
    }
}
