package defpackage;
public final class hof extends dnf implements Runnable {
    public final Runnable n;

    public hof(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return jg4.y("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (dnf.f.f(this, null, new wmf(e))) {
                dnf.g(this);
            }
            throw e;
        }
    }
}
