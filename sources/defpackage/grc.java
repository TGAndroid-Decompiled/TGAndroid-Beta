package defpackage;
public final class grc implements Runnable {
    public final lub a;

    public grc(lub lubVar) {
        this.a = lubVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
