package defpackage;
public final class vpf extends rof implements Runnable {
    public final Runnable n;

    public vpf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return wx6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (rof.f.f(this, null, new kof(e))) {
                rof.g(this);
            }
            throw e;
        }
    }
}
