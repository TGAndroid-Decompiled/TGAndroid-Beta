package defpackage;
public enum lzb extends szb {
    public lzb() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            nxb nxbVar = szb.a;
            if (d != '>') {
                if (d != 65535) {
                    cxbVar.m(this);
                    cxbVar.c = szb.D0;
                    return;
                }
                cxbVar.l(this);
                cxbVar.j();
                cxbVar.c = nxbVar;
                return;
            }
            cxbVar.j();
            cxbVar.c = nxbVar;
        }
    }
}
