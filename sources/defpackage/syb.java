package defpackage;
public enum syb extends izb {
    public syb() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        jwb jwbVar = swbVar.m;
        char d = kk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                dxb dxbVar = izb.a;
                if (d != '>') {
                    if (d != 65535) {
                        jwbVar.f.append(d);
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
            swbVar.c = izb.w0;
            return;
        }
        swbVar.m(this);
        jwbVar.f.append((char) 65533);
    }
}
