package defpackage;
public enum cre extends vre {
    public cre() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        boolean j = xl1Var.j();
        qpe qpeVar = vre.a;
        if (j) {
            fpeVar.l(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        } else if (xl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            xl1Var.a();
        } else if (xl1Var.m('>')) {
            fpeVar.j();
            fpeVar.a(qpeVar);
        } else if (xl1Var.l("PUBLIC")) {
            fpeVar.c = vre.v0;
        } else if (xl1Var.l("SYSTEM")) {
            fpeVar.c = vre.B0;
        } else {
            fpeVar.m(this);
            fpeVar.a(vre.G0);
        }
    }
}
