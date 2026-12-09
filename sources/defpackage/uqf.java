package defpackage;
public final class uqf extends qpf implements Runnable {
    public final Runnable n;

    public uqf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override
    public final String a() {
        return bh4.y("task=[", this.n.toString(), "]");
    }

    @Override
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (qpf.f.f(this, null, new jpf(e))) {
                qpf.g(this);
            }
            throw e;
        }
    }
}
