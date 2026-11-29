package defpackage;
public enum mzb extends szb {
    public mzb() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        nxb nxbVar = szb.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            cxbVar.j();
            cxbVar.c = nxbVar;
            return;
        }
        cxbVar.j();
        cxbVar.c = nxbVar;
    }
}
