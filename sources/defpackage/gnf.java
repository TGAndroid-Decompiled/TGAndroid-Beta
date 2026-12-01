package defpackage;
public final class gnf extends cmf implements Runnable {
    public final Runnable n;

    public gnf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return sw6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (cmf.f.f(this, null, new vlf(e))) {
                cmf.g(this);
            }
            throw e;
        }
    }
}
