package defpackage;
public final class psf extends lrf implements Runnable {
    public final Runnable n;

    public psf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return io4.x("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (lrf.f.f(this, null, new erf(e))) {
                lrf.g(this);
            }
            throw e;
        }
    }
}
