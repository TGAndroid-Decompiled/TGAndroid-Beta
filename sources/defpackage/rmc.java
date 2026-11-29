package defpackage;
public final class rmc implements Runnable {
    public final bqb a;

    public rmc(bqb bqbVar) {
        this.a = bqbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
