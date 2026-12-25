package defpackage;
public final class r5a implements Runnable {
    public final byte a;
    public final f6a b;
    public final Exception c;

    public r5a(f6a f6aVar, Exception exc, byte b) {
        this.a = b;
        this.b = f6aVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        f6a f6aVar = this.b;
        switch (b) {
            case 0:
                f6aVar.l(exc);
                return;
            case 1:
                f6aVar.l(exc);
                return;
            case 2:
                f6aVar.l(exc);
                return;
            default:
                f6aVar.l(exc);
                return;
        }
    }
}
