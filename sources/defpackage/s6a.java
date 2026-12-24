package defpackage;
public final class s6a implements Runnable {
    public final byte a;
    public final f7a b;
    public final Exception c;

    public s6a(f7a f7aVar, Exception exc, byte b) {
        this.a = b;
        this.b = f7aVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        f7a f7aVar = this.b;
        switch (b) {
            case 0:
                f7aVar.k(exc);
                return;
            case 1:
                f7aVar.k(exc);
                return;
            case 2:
                f7aVar.k(exc);
                return;
            default:
                f7aVar.k(exc);
                return;
        }
    }
}
