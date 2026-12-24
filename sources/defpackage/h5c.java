package defpackage;
public final class h5c implements Runnable {
    public final byte a;
    public final k5c b;

    public h5c(k5c k5cVar, byte b) {
        this.a = b;
        this.b = k5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
