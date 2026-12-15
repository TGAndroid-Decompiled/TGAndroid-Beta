package defpackage;
public final class fzd implements Runnable {
    public final o4e a;
    public final u2e b;

    public fzd(o4e o4eVar, u2e u2eVar) {
        this.a = o4eVar;
        this.b = u2eVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            u2e u2eVar = this.b;
            if (wzd.h.f(this.a, this, o4e.h(u2eVar))) {
                o4e.j(this.a);
            }
        }
    }
}
