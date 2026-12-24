package defpackage;
public final class pz9 implements Runnable {
    public final byte a;
    public final c0a b;
    public final Exception c;

    public pz9(c0a c0aVar, Exception exc, byte b) {
        this.a = b;
        this.b = c0aVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.h(exc);
                return;
            case 1:
                c0aVar.h(exc);
                return;
            case 2:
                c0aVar.h(exc);
                return;
            default:
                c0aVar.h(exc);
                return;
        }
    }
}
