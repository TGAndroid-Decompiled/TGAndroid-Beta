package defpackage;
public enum myb extends szb {
    public myb() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        nxb nxbVar = szb.a;
        if (d != '>') {
            if (d != 65535) {
                cxbVar.m(this);
                il1Var.q();
                cxbVar.c = szb.X;
                return;
            }
            cxbVar.l(this);
            cxbVar.c = nxbVar;
            return;
        }
        cxbVar.i.l = true;
        cxbVar.k();
        cxbVar.c = nxbVar;
    }
}
