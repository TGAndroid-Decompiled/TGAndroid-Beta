package defpackage;
public final class ogf implements Runnable {
    public final cie a;

    public ogf(cie cieVar) {
        this.a = cieVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
