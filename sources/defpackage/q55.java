package defpackage;
public final class q55 implements Runnable {
    public final byte a;
    public final iic b;
    public final Exception c;

    public q55(iic iicVar, Exception exc, byte b) {
        this.a = b;
        this.b = iicVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                iicVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                iicVar.a(null, str);
                return;
            case 2:
                iicVar.a(null, exc.getMessage());
                return;
            default:
                iicVar.a(null, exc.getMessage());
                return;
        }
    }
}
