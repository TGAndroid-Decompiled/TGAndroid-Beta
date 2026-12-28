package defpackage;
public final class s95 implements Runnable {
    public final byte a;
    public final w7f b;
    public final Exception c;

    public s95(w7f w7fVar, Exception exc, byte b) {
        this.a = b;
        this.b = w7fVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                w7fVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                w7fVar.a(null, str);
                return;
            case 2:
                w7fVar.a(null, exc.getMessage());
                return;
            default:
                w7fVar.a(null, exc.getMessage());
                return;
        }
    }
}
