package defpackage;
public enum pre extends vre {
    public pre() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        qpe qpeVar = vre.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            fpeVar.j();
            fpeVar.c = qpeVar;
            return;
        }
        fpeVar.j();
        fpeVar.c = qpeVar;
    }
}
