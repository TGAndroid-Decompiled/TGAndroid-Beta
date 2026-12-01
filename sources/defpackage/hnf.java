package defpackage;
public final class hnf extends dmf implements Runnable {
    public final Runnable n;

    public hnf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return rw6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (dmf.f.f(this, null, new wlf(e))) {
                dmf.g(this);
            }
            throw e;
        }
    }
}
