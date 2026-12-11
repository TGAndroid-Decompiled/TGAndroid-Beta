package defpackage;
public enum o2c extends a5c {
    public o2c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(k2c k2cVar, rl1 rl1Var) {
        k2cVar.h("</".concat(k2cVar.h.toString()));
        rl1Var.q();
        k2cVar.c = a5c.c;
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            String e = rl1Var.e();
            k2cVar.i.y(e);
            k2cVar.h.append(e);
            return;
        }
        char d = rl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(k2cVar, rl1Var);
                } else if (k2cVar.n()) {
                    k2cVar.k();
                    k2cVar.c = a5c.a;
                } else {
                    e(k2cVar, rl1Var);
                }
            } else if (k2cVar.n()) {
                k2cVar.c = a5c.f0;
            } else {
                e(k2cVar, rl1Var);
            }
        } else if (k2cVar.n()) {
            k2cVar.c = a5c.X;
        } else {
            e(k2cVar, rl1Var);
        }
    }
}
