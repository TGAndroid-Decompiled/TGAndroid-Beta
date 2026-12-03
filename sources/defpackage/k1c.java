package defpackage;
public enum k1c extends q2c {
    public k1c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        l0c l0cVar = q2c.a;
        if (d != '>') {
            if (d != 65535) {
                a0cVar.m(this);
                kl1Var.q();
                a0cVar.c = q2c.X;
                return;
            }
            a0cVar.l(this);
            a0cVar.c = l0cVar;
            return;
        }
        a0cVar.i.l = true;
        a0cVar.k();
        a0cVar.c = l0cVar;
    }
}
