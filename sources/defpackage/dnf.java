package defpackage;
public final class dnf extends zlf implements Runnable {
    public final Runnable n;

    public dnf(Runnable runnable) {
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
            if (zlf.f.f(this, null, new slf(e))) {
                zlf.g(this);
            }
            throw e;
        }
    }
}
