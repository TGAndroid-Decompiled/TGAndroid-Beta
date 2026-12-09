package defpackage;
public final class gsc implements Runnable {
    public final ovb a;

    public gsc(ovb ovbVar) {
        this.a = ovbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
