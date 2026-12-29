package defpackage;
public final class tii extends phi implements Runnable {
    public final Runnable n;

    public tii(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return zt6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (phi.f.f(this, null, new ihi(e))) {
                phi.g(this);
            }
            throw e;
        }
    }
}
