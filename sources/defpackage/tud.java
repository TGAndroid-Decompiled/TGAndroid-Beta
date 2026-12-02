package defpackage;
public final class tud implements Runnable {
    public final c0e a;
    public final iyd b;

    public tud(c0e c0eVar, iyd iydVar) {
        this.a = c0eVar;
        this.b = iydVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            iyd iydVar = this.b;
            if (kvd.h.f(this.a, this, c0e.h(iydVar))) {
                c0e.j(this.a);
            }
        }
    }
}
