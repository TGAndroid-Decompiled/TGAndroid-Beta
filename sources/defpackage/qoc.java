package defpackage;
public final class qoc implements Runnable {
    public final asb a;

    public qoc(asb asbVar) {
        this.a = asbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
