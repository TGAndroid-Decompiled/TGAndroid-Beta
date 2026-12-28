package defpackage;
public enum dre extends vre {
    public dre() {
        super("AfterDoctypePublicKeyword", 54);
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
                    fpeVar.m(this);
                    fpeVar.j();
                    fpeVar.c = qpeVar;
                    return;
                }
                fpeVar.m(this);
                fpeVar.c = vre.y0;
                return;
            }
            fpeVar.m(this);
            fpeVar.c = vre.x0;
            return;
        }
        fpeVar.c = vre.w0;
    }
}
