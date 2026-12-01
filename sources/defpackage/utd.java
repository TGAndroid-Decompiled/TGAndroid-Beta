package defpackage;
public final class utd implements Runnable {
    public final czd a;
    public final ixd b;

    public utd(czd czdVar, ixd ixdVar) {
        this.a = czdVar;
        this.b = ixdVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            ixd ixdVar = this.b;
            if (lud.h.f(this.a, this, czd.h(ixdVar))) {
                czd.j(this.a);
            }
        }
    }
}
