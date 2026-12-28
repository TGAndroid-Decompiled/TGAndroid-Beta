package defpackage;
public enum hre extends vre {
    public hre() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    qpe qpeVar = vre.a;
                    if (d != '>') {
                        if (d != 65535) {
                            fpeVar.m(this);
                            fpeVar.c = vre.G0;
                            return;
                        }
                        fpeVar.l(this);
                        fpeVar.j();
                        fpeVar.c = qpeVar;
                        return;
                    }
                    fpeVar.j();
                    fpeVar.c = qpeVar;
                    return;
                }
                fpeVar.m(this);
                fpeVar.c = vre.E0;
                return;
            }
            fpeVar.m(this);
            fpeVar.c = vre.D0;
            return;
        }
        fpeVar.c = vre.A0;
    }
}
