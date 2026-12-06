package defpackage;
public final class nwd implements Runnable {
    public final w1e a;
    public final b0e b;

    public nwd(w1e w1eVar, b0e b0eVar) {
        this.a = w1eVar;
        this.b = b0eVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            b0e b0eVar = this.b;
            if (exd.h.f(this.a, this, w1e.h(b0eVar))) {
                w1e.j(this.a);
            }
        }
    }
}
