package defpackage;
public final class iwd implements Runnable {
    public final r1e a;
    public final xzd b;

    public iwd(r1e r1eVar, xzd xzdVar) {
        this.a = r1eVar;
        this.b = xzdVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            xzd xzdVar = this.b;
            if (zwd.h.f(this.a, this, r1e.h(xzdVar))) {
                r1e.j(this.a);
            }
        }
    }
}
