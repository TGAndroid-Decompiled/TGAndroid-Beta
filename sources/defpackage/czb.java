package defpackage;
public enum czb extends szb {
    public czb() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        char d = il1Var.d();
        if (d != 0) {
            if (d != '\"') {
                nxb nxbVar = szb.a;
                if (d != '>') {
                    if (d != 65535) {
                        twbVar.f.append(d);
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
            cxbVar.c = szb.w0;
            return;
        }
        cxbVar.m(this);
        twbVar.f.append((char) 65533);
    }
}
