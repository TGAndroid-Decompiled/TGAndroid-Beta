package defpackage;
public enum vgc extends rhc {
    public vgc() {
        super("Doctype", 50);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        wgc wgcVar = rhc.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    bfcVar.m(this);
                    bfcVar.c = wgcVar;
                    return;
                }
                bfcVar.l(this);
            }
            bfcVar.m(this);
            bfcVar.m.s();
            bfcVar.j();
            bfcVar.c = rhc.a;
            return;
        }
        bfcVar.c = wgcVar;
    }
}
