package defpackage;
public final class t6d implements Runnable {
    public final m7c a;

    public t6d(m7c m7cVar) {
        this.a = m7cVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
