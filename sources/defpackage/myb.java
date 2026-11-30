package defpackage;
public enum myb extends izb {
    public myb() {
        super("Doctype", 50);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        nyb nybVar = izb.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    swbVar.m(this);
                    swbVar.c = nybVar;
                    return;
                }
                swbVar.l(this);
            }
            swbVar.m(this);
            swbVar.m.s();
            swbVar.j();
            swbVar.c = izb.a;
            return;
        }
        swbVar.c = nybVar;
    }
}
