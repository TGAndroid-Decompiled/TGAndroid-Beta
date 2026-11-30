package defpackage;
public enum qzb extends p0c {
    public qzb() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        pxb pxbVar = zxbVar.n;
        char d = kk1Var.d();
        ozb ozbVar = p0c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    kyb kybVar = p0c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            zxbVar.m(this);
                            StringBuilder sb = pxbVar.e;
                            sb.append("--");
                            sb.append(d);
                            zxbVar.c = ozbVar;
                            return;
                        }
                        zxbVar.l(this);
                        zxbVar.i();
                        zxbVar.c = kybVar;
                        return;
                    }
                    zxbVar.i();
                    zxbVar.c = kybVar;
                    return;
                }
                zxbVar.m(this);
                pxbVar.e.append('-');
                return;
            }
            zxbVar.m(this);
            zxbVar.c = p0c.n0;
            return;
        }
        zxbVar.m(this);
        StringBuilder sb2 = pxbVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        zxbVar.c = ozbVar;
    }
}
