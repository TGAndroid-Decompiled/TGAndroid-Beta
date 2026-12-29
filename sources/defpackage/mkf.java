package defpackage;
public final class mkf implements Runnable {
    public final ale a;

    public mkf(ale aleVar) {
        this.a = aleVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
