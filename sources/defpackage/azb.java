package defpackage;
public enum azb extends izb {
    public azb() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        char d = kk1Var.d();
        if (d != 0) {
            if (d != '\'') {
                dxb dxbVar = izb.a;
                if (d != '>') {
                    if (d != 65535) {
                        jwbVar.g.append(d);
                        return;
                    }
                    swbVar.l(this);
                    swbVar.j();
                    swbVar.c = dxbVar;
                    return;
                }
                swbVar.m(this);
                swbVar.j();
                swbVar.c = dxbVar;
                return;
            }
            swbVar.c = izb.C0;
            return;
        }
        swbVar.m(this);
        jwbVar.g.append((char) 65533);
    }
}
