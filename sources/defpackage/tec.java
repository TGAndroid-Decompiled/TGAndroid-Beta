package defpackage;
public enum tec extends lfc {
    public tec() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    gdc gdcVar = lfc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            vccVar.m(this);
                            vccVar.c = lfc.G0;
                            return;
                        }
                        vccVar.l(this);
                        vccVar.j();
                        vccVar.c = gdcVar;
                        return;
                    }
                    vccVar.m(this);
                    vccVar.j();
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.m(this);
                vccVar.c = lfc.y0;
                return;
            }
            vccVar.m(this);
            vccVar.c = lfc.x0;
            return;
        }
        vccVar.c = lfc.w0;
    }
}
