package defpackage;
public enum ryb extends szb {
    public ryb() {
        super("Comment", 46);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        swb swbVar = cxbVar.n;
        char i = il1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    swbVar.e.append(il1Var.g('-', 0));
                    return;
                }
                cxbVar.l(this);
                cxbVar.i();
                cxbVar.c = szb.a;
                return;
            }
            cxbVar.a(szb.l0);
            return;
        }
        cxbVar.m(this);
        il1Var.a();
        swbVar.e.append((char) 65533);
    }
}
