package defpackage;
public final class cuc implements Runnable {
    public final ixb a;

    public cuc(ixb ixbVar) {
        this.a = ixbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
