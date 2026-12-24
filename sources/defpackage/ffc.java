package defpackage;
public enum ffc extends rhc {
    public ffc() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(bfc bfcVar, on1 on1Var) {
        bfcVar.h("</".concat(bfcVar.h.toString()));
        on1Var.q();
        bfcVar.c = rhc.c;
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            String e = on1Var.e();
            bfcVar.i.y(e);
            bfcVar.h.append(e);
            return;
        }
        char d = on1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(bfcVar, on1Var);
                } else if (bfcVar.n()) {
                    bfcVar.k();
                    bfcVar.c = rhc.a;
                } else {
                    e(bfcVar, on1Var);
                }
            } else if (bfcVar.n()) {
                bfcVar.c = rhc.i0;
            } else {
                e(bfcVar, on1Var);
            }
        } else if (bfcVar.n()) {
            bfcVar.c = rhc.a0;
        } else {
            e(bfcVar, on1Var);
        }
    }
}
