package defpackage;
public enum hzb extends szb {
    public hzb() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    nxb nxbVar = szb.a;
                    if (d != '>') {
                        if (d != 65535) {
                            cxbVar.m(this);
                            cxbVar.j();
                            return;
                        }
                        cxbVar.l(this);
                        cxbVar.j();
                        cxbVar.c = nxbVar;
                        return;
                    }
                    cxbVar.m(this);
                    cxbVar.j();
                    cxbVar.c = nxbVar;
                    return;
                }
                cxbVar.m(this);
                cxbVar.c = szb.B0;
                return;
            }
            cxbVar.m(this);
            cxbVar.c = szb.A0;
            return;
        }
        cxbVar.c = szb.z0;
    }
}
