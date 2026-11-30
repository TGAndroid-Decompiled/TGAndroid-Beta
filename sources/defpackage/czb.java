package defpackage;
public enum czb extends izb {
    public czb() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        dxb dxbVar = izb.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            swbVar.j();
            swbVar.c = dxbVar;
            return;
        }
        swbVar.j();
        swbVar.c = dxbVar;
    }
}
