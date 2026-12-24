package defpackage;
public final class ce5 implements Runnable {
    public final byte a;
    public final dyc b;
    public final Exception c;

    public ce5(dyc dycVar, Exception exc, byte b) {
        this.a = b;
        this.b = dycVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                dycVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                dycVar.a(null, str);
                return;
            case 2:
                dycVar.a(null, exc.getMessage());
                return;
            default:
                dycVar.a(null, exc.getMessage());
                return;
        }
    }
}
