package defpackage;
public final class bwf extends xuf implements Runnable {
    public final Runnable n;

    public bwf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return ho4.x("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (xuf.f.f(this, null, new quf(e))) {
                xuf.g(this);
            }
            throw e;
        }
    }
}
