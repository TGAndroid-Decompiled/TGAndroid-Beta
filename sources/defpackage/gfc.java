package defpackage;
public enum gfc extends hgc {
    public gfc() {
        super("Comment", 46);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char i = mn1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    hdcVar.e.append(mn1Var.g('-', 0));
                    return;
                }
                rdcVar.l(this);
                rdcVar.i();
                rdcVar.c = hgc.a;
                return;
            }
            rdcVar.a(hgc.o0);
            return;
        }
        rdcVar.m(this);
        mn1Var.a();
        hdcVar.e.append((char) 65533);
    }
}
