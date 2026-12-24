package defpackage;
public final class ixc implements Runnable {
    public final pzb a;

    public ixc(pzb pzbVar) {
        this.a = pzbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
