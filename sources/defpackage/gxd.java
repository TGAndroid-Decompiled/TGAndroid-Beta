package defpackage;
public final class gxd implements Runnable {
    public final p2e a;
    public final u0e b;

    public gxd(p2e p2eVar, u0e u0eVar) {
        this.a = p2eVar;
        this.b = u0eVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            u0e u0eVar = this.b;
            if (xxd.h.f(this.a, this, p2e.h(u0eVar))) {
                p2e.j(this.a);
            }
        }
    }
}
