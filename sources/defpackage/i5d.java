package defpackage;
public final class i5d implements Runnable {
    public final f6c a;

    public i5d(f6c f6cVar) {
        this.a = f6cVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
