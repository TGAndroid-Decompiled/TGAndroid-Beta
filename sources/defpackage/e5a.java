package defpackage;
public final class e5a implements Runnable {
    public final byte a;
    public final r5a b;
    public final Exception c;

    public e5a(r5a r5aVar, Exception exc, byte b) {
        this.a = b;
        this.b = r5aVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                r5aVar.k(exc);
                return;
            case 1:
                r5aVar.k(exc);
                return;
            case 2:
                r5aVar.k(exc);
                return;
            default:
                r5aVar.k(exc);
                return;
        }
    }
}
