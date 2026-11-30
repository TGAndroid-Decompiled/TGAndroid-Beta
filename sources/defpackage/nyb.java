package defpackage;
public enum nyb extends izb {
    public nyb() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        boolean o = kk1Var.o();
        oyb oybVar = izb.q0;
        if (o) {
            jwbVar.s();
            swbVar.c = oybVar;
            return;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        jwbVar.s();
                        jwbVar.e.append(d);
                        swbVar.c = oybVar;
                        return;
                    }
                    return;
                }
                swbVar.l(this);
                jwbVar.s();
                swbVar.j();
                swbVar.c = izb.a;
                return;
            }
            return;
        }
        swbVar.m(this);
        jwbVar.s();
        jwbVar.e.append((char) 65533);
        swbVar.c = oybVar;
    }
}
