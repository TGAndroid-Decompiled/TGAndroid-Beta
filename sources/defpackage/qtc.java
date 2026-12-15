package defpackage;
public final class qtc implements Runnable {
    public final xwb a;

    public qtc(xwb xwbVar) {
        this.a = xwbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
