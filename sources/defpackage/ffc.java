package defpackage;
public enum ffc extends lfc {
    public ffc() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        gdc gdcVar = lfc.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            vccVar.j();
            vccVar.c = gdcVar;
            return;
        }
        vccVar.j();
        vccVar.c = gdcVar;
    }
}
