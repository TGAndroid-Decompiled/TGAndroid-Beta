package defpackage;
public final class qpc implements Runnable {
    public final xsb a;

    public qpc(xsb xsbVar) {
        this.a = xsbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
