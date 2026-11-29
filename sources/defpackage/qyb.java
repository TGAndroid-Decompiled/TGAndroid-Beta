package defpackage;
public enum qyb extends szb {
    public qyb() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        swb swbVar = cxbVar.n;
        char d = il1Var.d();
        ryb rybVar = szb.k0;
        if (d != 0) {
            if (d != '-') {
                nxb nxbVar = szb.a;
                if (d != '>') {
                    if (d != 65535) {
                        swbVar.e.append(d);
                        cxbVar.c = rybVar;
                        return;
                    }
                    cxbVar.l(this);
                    cxbVar.i();
                    cxbVar.c = nxbVar;
                    return;
                }
                cxbVar.m(this);
                cxbVar.i();
                cxbVar.c = nxbVar;
                return;
            }
            cxbVar.c = szb.j0;
            return;
        }
        cxbVar.m(this);
        swbVar.e.append((char) 65533);
        cxbVar.c = rybVar;
    }
}
