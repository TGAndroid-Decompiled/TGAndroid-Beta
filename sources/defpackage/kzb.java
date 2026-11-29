package defpackage;
public enum kzb extends szb {
    public kzb() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        twb twbVar = cxbVar.m;
        char d = il1Var.d();
        if (d != 0) {
            if (d != '\'') {
                nxb nxbVar = szb.a;
                if (d != '>') {
                    if (d != 65535) {
                        twbVar.g.append(d);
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
            cxbVar.c = szb.C0;
            return;
        }
        cxbVar.m(this);
        twbVar.g.append((char) 65533);
    }
}
