package defpackage;
public final class l75 implements Runnable {
    public final byte a;
    public final zkc b;
    public final Exception c;

    public l75(zkc zkcVar, Exception exc, byte b) {
        this.a = b;
        this.b = zkcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                zkcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                zkcVar.a(null, str);
                return;
            case 2:
                zkcVar.a(null, exc.getMessage());
                return;
            default:
                zkcVar.a(null, exc.getMessage());
                return;
        }
    }
}
