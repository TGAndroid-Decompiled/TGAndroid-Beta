package defpackage;
public enum bgc extends hgc {
    public bgc() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        cec cecVar = hgc.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            rdcVar.j();
            rdcVar.c = cecVar;
            return;
        }
        rdcVar.j();
        rdcVar.c = cecVar;
    }
}
