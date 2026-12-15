package defpackage;
public final class auc implements Runnable {
    public final gxb a;

    public auc(gxb gxbVar) {
        this.a = gxbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
