package defpackage;
public final class tsf extends prf implements Runnable {
    public final Runnable n;

    public tsf(Runnable runnable) {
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
            if (prf.f.f(this, null, new irf(e))) {
                prf.g(this);
            }
            throw e;
        }
    }
}
