package defpackage;
public final class hmc implements Runnable {
    public final qpb a;

    public hmc(qpb qpbVar) {
        this.a = qpbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
