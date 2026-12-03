package defpackage;
public final class rpc implements Runnable {
    public final ysb a;

    public rpc(ysb ysbVar) {
        this.a = ysbVar;
    }

    @Override
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
