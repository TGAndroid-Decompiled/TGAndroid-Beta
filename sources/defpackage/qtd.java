package defpackage;
public final class qtd implements Runnable {
    public final yyd a;
    public final exd b;

    public qtd(yyd yydVar, exd exdVar) {
        this.a = yydVar;
        this.b = exdVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            exd exdVar = this.b;
            if (hud.h.f(this.a, this, yyd.h(exdVar))) {
                yyd.j(this.a);
            }
        }
    }
}
