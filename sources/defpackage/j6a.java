package defpackage;
public final class j6a implements Runnable {
    public final byte a;
    public final y6a b;
    public final Exception c;

    public j6a(y6a y6aVar, Exception exc, byte b) {
        this.a = b;
        this.b = y6aVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                y6aVar.l(exc);
                return;
            case 1:
                y6aVar.l(exc);
                return;
            case 2:
                y6aVar.l(exc);
                return;
            default:
                y6aVar.l(exc);
                return;
        }
    }
}
