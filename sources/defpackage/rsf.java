package defpackage;
public final class rsf extends nrf implements Runnable {
    public final Runnable n;

    public rsf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return jo4.x("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (nrf.f.f(this, null, new grf(e))) {
                nrf.g(this);
            }
            throw e;
        }
    }
}
