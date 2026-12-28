package defpackage;
public enum oqe extends vre {
    public oqe() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        gqe gqeVar = vre.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                qpe qpeVar = vre.a;
                if (d != '>') {
                    if (d != 65535) {
                        fpeVar.m(this);
                        xl1Var.q();
                        fpeVar.c = gqeVar;
                        return;
                    }
                    fpeVar.l(this);
                    fpeVar.c = qpeVar;
                    return;
                }
                fpeVar.k();
                fpeVar.c = qpeVar;
                return;
            }
            fpeVar.c = vre.i0;
            return;
        }
        fpeVar.c = gqeVar;
    }
}
