package defpackage;
public enum phc extends rhc {
    public phc() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char i = on1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (on1Var.o()) {
                        bfcVar.d(true);
                        bfcVar.c = rhc.r;
                        return;
                    }
                    bfcVar.m(this);
                    bfcVar.f('<');
                    bfcVar.c = rhc.a;
                    return;
                }
                bfcVar.a(rhc.j0);
                return;
            }
            bfcVar.a(rhc.n);
            return;
        }
        bfcVar.a(rhc.k0);
    }
}
