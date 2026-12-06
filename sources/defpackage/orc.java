package defpackage;
public final class orc implements Runnable {
    public final sub a;

    public orc(sub subVar) {
        this.a = subVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
