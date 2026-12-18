package defpackage;
public final class k4d implements Runnable {
    public final k5c a;

    public k4d(k5c k5cVar) {
        this.a = k5cVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
