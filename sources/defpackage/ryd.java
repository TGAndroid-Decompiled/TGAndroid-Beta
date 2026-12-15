package defpackage;
public final class ryd implements Runnable {
    public final a4e a;
    public final g2e b;

    public ryd(a4e a4eVar, g2e g2eVar) {
        this.a = a4eVar;
        this.b = g2eVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            g2e g2eVar = this.b;
            if (izd.h.f(this.a, this, a4e.h(g2eVar))) {
                a4e.j(this.a);
            }
        }
    }
}
