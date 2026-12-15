package defpackage;
public final class fsf extends brf implements Runnable {
    public final Runnable n;

    public fsf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return go4.x("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (brf.f.f(this, null, new uqf(e))) {
                brf.g(this);
            }
            throw e;
        }
    }
}
