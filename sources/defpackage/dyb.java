package defpackage;
public enum dyb extends p0c {
    public dyb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(zxb zxbVar, kk1 kk1Var) {
        zxbVar.h("</".concat(zxbVar.h.toString()));
        kk1Var.q();
        zxbVar.c = p0c.c;
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            String e = kk1Var.e();
            zxbVar.i.y(e);
            zxbVar.h.append(e);
            return;
        }
        char d = kk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(zxbVar, kk1Var);
                } else if (zxbVar.n()) {
                    zxbVar.k();
                    zxbVar.c = p0c.a;
                } else {
                    e(zxbVar, kk1Var);
                }
            } else if (zxbVar.n()) {
                zxbVar.c = p0c.f0;
            } else {
                e(zxbVar, kk1Var);
            }
        } else if (zxbVar.n()) {
            zxbVar.c = p0c.X;
        } else {
            e(zxbVar, kk1Var);
        }
    }
}
