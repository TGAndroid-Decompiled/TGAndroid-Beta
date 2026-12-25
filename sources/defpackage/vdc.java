package defpackage;
public enum vdc extends hgc {
    public vdc() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(rdc rdcVar, mn1 mn1Var) {
        rdcVar.h("</".concat(rdcVar.h.toString()));
        mn1Var.q();
        rdcVar.c = hgc.c;
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            String e = mn1Var.e();
            rdcVar.i.y(e);
            rdcVar.h.append(e);
            return;
        }
        char d = mn1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(rdcVar, mn1Var);
                } else if (rdcVar.n()) {
                    rdcVar.k();
                    rdcVar.c = hgc.a;
                } else {
                    e(rdcVar, mn1Var);
                }
            } else if (rdcVar.n()) {
                rdcVar.c = hgc.i0;
            } else {
                e(rdcVar, mn1Var);
            }
        } else if (rdcVar.n()) {
            rdcVar.c = hgc.a0;
        } else {
            e(rdcVar, mn1Var);
        }
    }
}
