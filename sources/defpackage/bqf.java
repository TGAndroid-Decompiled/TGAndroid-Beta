package defpackage;
public final class bqf extends xof implements Runnable {
    public final Runnable n;

    public bqf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return xg4.y("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (xof.f.f(this, null, new qof(e))) {
                xof.g(this);
            }
            throw e;
        }
    }
}
