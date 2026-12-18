package defpackage;
public enum afc extends lfc {
    public afc() {
        super("AfterDoctypeSystemKeyword", 60);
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
                            vccVar.j();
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
                vccVar.c = lfc.E0;
                return;
            }
            vccVar.m(this);
            vccVar.c = lfc.D0;
            return;
        }
        vccVar.c = lfc.C0;
    }
}
