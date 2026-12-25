package defpackage;
public enum fgc extends hgc {
    public fgc() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char i = mn1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (mn1Var.o()) {
                        rdcVar.d(true);
                        rdcVar.c = hgc.r;
                        return;
                    }
                    rdcVar.m(this);
                    rdcVar.f('<');
                    rdcVar.c = hgc.a;
                    return;
                }
                rdcVar.a(hgc.j0);
                return;
            }
            rdcVar.a(hgc.n);
            return;
        }
        rdcVar.a(hgc.k0);
    }
}
