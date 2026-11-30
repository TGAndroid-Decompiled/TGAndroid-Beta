package defpackage;
public enum oyb extends izb {
    public oyb() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        if (kk1Var.o()) {
            jwbVar.e.append(kk1Var.e());
            return;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                dxb dxbVar = izb.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            jwbVar.e.append(d);
                            return;
                        }
                    } else {
                        swbVar.l(this);
                        swbVar.j();
                        swbVar.c = dxbVar;
                        return;
                    }
                } else {
                    swbVar.j();
                    swbVar.c = dxbVar;
                    return;
                }
            }
            swbVar.c = izb.r0;
            return;
        }
        swbVar.m(this);
        jwbVar.e.append((char) 65533);
    }
}
