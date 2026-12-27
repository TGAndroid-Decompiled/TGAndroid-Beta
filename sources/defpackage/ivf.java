package defpackage;
public final class ivf implements Runnable {
    public final p0g a;
    public final wyf b;

    public ivf(p0g p0gVar, wyf wyfVar) {
        this.a = p0gVar;
        this.b = wyfVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            wyf wyfVar = this.b;
            if (zvf.h.f(this.a, this, p0g.h(wyfVar))) {
                p0g.j(this.a);
            }
        }
    }
}
