package defpackage;
public final class g65 implements Runnable {
    public final byte a;
    public final fkc b;
    public final Exception c;

    public g65(fkc fkcVar, Exception exc, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                fkcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                fkcVar.a(null, str);
                return;
            case 2:
                fkcVar.a(null, exc.getMessage());
                return;
            default:
                fkcVar.a(null, exc.getMessage());
                return;
        }
    }
}
