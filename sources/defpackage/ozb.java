package defpackage;
public enum ozb extends p0c {
    public ozb() {
        super("Comment", 46);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        pxb pxbVar = zxbVar.n;
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    pxbVar.e.append(kk1Var.g('-', 0));
                    return;
                }
                zxbVar.l(this);
                zxbVar.i();
                zxbVar.c = p0c.a;
                return;
            }
            zxbVar.a(p0c.l0);
            return;
        }
        zxbVar.m(this);
        kk1Var.a();
        pxbVar.e.append((char) 65533);
    }
}
