package defpackage;
public enum gxb extends szb {
    public gxb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(cxb cxbVar, il1 il1Var) {
        cxbVar.h("</".concat(cxbVar.h.toString()));
        il1Var.q();
        cxbVar.c = szb.c;
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            String e = il1Var.e();
            cxbVar.i.y(e);
            cxbVar.h.append(e);
            return;
        }
        char d = il1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(cxbVar, il1Var);
                } else if (cxbVar.n()) {
                    cxbVar.k();
                    cxbVar.c = szb.a;
                } else {
                    e(cxbVar, il1Var);
                }
            } else if (cxbVar.n()) {
                cxbVar.c = szb.f0;
            } else {
                e(cxbVar, il1Var);
            }
        } else if (cxbVar.n()) {
            cxbVar.c = szb.X;
        } else {
            e(cxbVar, il1Var);
        }
    }
}
