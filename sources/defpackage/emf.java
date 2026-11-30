package defpackage;
public final class emf extends alf implements Runnable {
    public final Runnable n;

    public emf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return uv6.o("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (alf.f.f(this, null, new tkf(e))) {
                alf.g(this);
            }
            throw e;
        }
    }
}
