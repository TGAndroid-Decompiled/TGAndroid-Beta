package defpackage;
public final class mqf extends ipf implements Runnable {
    public final Runnable n;

    public mqf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return ah4.y("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ipf.f.f(this, null, new bpf(e))) {
                ipf.g(this);
            }
            throw e;
        }
    }
}
