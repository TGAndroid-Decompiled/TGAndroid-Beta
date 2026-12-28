package defpackage;
public enum pqe extends vre {
    public pqe() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        qpe qpeVar = vre.a;
        if (d != '>') {
            if (d != 65535) {
                fpeVar.m(this);
                xl1Var.q();
                fpeVar.c = vre.a0;
                return;
            }
            fpeVar.l(this);
            fpeVar.c = qpeVar;
            return;
        }
        fpeVar.i.l = true;
        fpeVar.k();
        fpeVar.c = qpeVar;
    }
}
