package defpackage;
public final class pnc implements Runnable {
    public final yqb a;

    public pnc(yqb yqbVar) {
        this.a = yqbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
