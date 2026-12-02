package defpackage;
public final class r55 implements Runnable {
    public final byte a;
    public final jic b;
    public final Exception c;

    public r55(jic jicVar, Exception exc, byte b) {
        this.a = b;
        this.b = jicVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                jicVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                jicVar.a(null, str);
                return;
            case 2:
                jicVar.a(null, exc.getMessage());
                return;
            default:
                jicVar.a(null, exc.getMessage());
                return;
        }
    }
}
