package defpackage;
public final class toc implements Runnable {
    public final dsb a;

    public toc(dsb dsbVar) {
        this.a = dsbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
