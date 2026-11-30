package defpackage;
public enum nzb extends p0c {
    public nzb() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        pxb pxbVar = zxbVar.n;
        char d = kk1Var.d();
        ozb ozbVar = p0c.k0;
        if (d != 0) {
            if (d != '-') {
                kyb kybVar = p0c.a;
                if (d != '>') {
                    if (d != 65535) {
                        pxbVar.e.append(d);
                        zxbVar.c = ozbVar;
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.i();
                    zxbVar.c = kybVar;
                    return;
                }
                zxbVar.m(this);
                zxbVar.i();
                zxbVar.c = kybVar;
                return;
            }
            zxbVar.c = p0c.j0;
            return;
        }
        zxbVar.m(this);
        pxbVar.e.append((char) 65533);
        zxbVar.c = ozbVar;
    }
}
