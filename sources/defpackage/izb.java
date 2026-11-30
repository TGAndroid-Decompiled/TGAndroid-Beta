package defpackage;
public enum izb extends p0c {
    public izb() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        azb azbVar = p0c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                kyb kybVar = p0c.a;
                if (d != '>') {
                    if (d != 65535) {
                        zxbVar.m(this);
                        kk1Var.q();
                        zxbVar.c = azbVar;
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.c = kybVar;
                    return;
                }
                zxbVar.k();
                zxbVar.c = kybVar;
                return;
            }
            zxbVar.c = p0c.f0;
            return;
        }
        zxbVar.c = azbVar;
    }
}
