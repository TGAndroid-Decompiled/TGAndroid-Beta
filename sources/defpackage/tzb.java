package defpackage;
public enum tzb extends p0c {
    public tzb() {
        super("Doctype", 50);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        uzb uzbVar = p0c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    zxbVar.m(this);
                    zxbVar.c = uzbVar;
                    return;
                }
                zxbVar.l(this);
            }
            zxbVar.m(this);
            zxbVar.m.s();
            zxbVar.j();
            zxbVar.c = p0c.a;
            return;
        }
        zxbVar.c = uzbVar;
    }
}
