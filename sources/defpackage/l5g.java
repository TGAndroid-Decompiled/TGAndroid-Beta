package defpackage;
public final class l5g extends h4g implements Runnable {
    public final Runnable n;

    public l5g(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return yz6.m("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (h4g.f.f(this, null, new a4g(e))) {
                h4g.g(this);
            }
            throw e;
        }
    }
}
