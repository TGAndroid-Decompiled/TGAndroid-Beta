package defpackage;
public final class p2e implements Runnable {
    public final w7e a;
    public final d6e b;

    public p2e(w7e w7eVar, d6e d6eVar) {
        this.a = w7eVar;
        this.b = d6eVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            d6e d6eVar = this.b;
            if (g3e.h.f(this.a, this, w7e.h(d6eVar))) {
                w7e.j(this.a);
            }
        }
    }
}
