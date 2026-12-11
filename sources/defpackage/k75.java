package defpackage;
public final class k75 implements Runnable {
    public final byte a;
    public final qkc b;
    public final Exception c;

    public k75(qkc qkcVar, Exception exc, byte b) {
        this.a = b;
        this.b = qkcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                qkcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                qkcVar.a(null, str);
                return;
            case 2:
                qkcVar.a(null, exc.getMessage());
                return;
            default:
                qkcVar.a(null, exc.getMessage());
                return;
        }
    }
}
