package defpackage;
public enum lyb extends szb {
    public lyb() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        dyb dybVar = szb.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                nxb nxbVar = szb.a;
                if (d != '>') {
                    if (d != 65535) {
                        cxbVar.m(this);
                        il1Var.q();
                        cxbVar.c = dybVar;
                        return;
                    }
                    cxbVar.l(this);
                    cxbVar.c = nxbVar;
                    return;
                }
                cxbVar.k();
                cxbVar.c = nxbVar;
                return;
            }
            cxbVar.c = szb.f0;
            return;
        }
        cxbVar.c = dybVar;
    }
}
