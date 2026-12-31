package defpackage;
public final class qsf implements Runnable {
    public final cue a;

    public qsf(cue cueVar) {
        this.a = cueVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
