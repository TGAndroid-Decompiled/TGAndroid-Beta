package defpackage;
public final class mkf extends ijf implements Runnable {
    public final Runnable n;

    public mkf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return me4.y("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ijf.f.f(this, null, new bjf(e))) {
                ijf.g(this);
            }
            throw e;
        }
    }
}
