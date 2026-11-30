package defpackage;
public enum gyb extends izb {
    public gyb() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        iwb iwbVar = swbVar.n;
        char d = kk1Var.d();
        hyb hybVar = izb.k0;
        if (d != 0) {
            if (d != '-') {
                dxb dxbVar = izb.a;
                if (d != '>') {
                    if (d != 65535) {
                        iwbVar.e.append(d);
                        swbVar.c = hybVar;
                        return;
                    }
                    swbVar.l(this);
                    swbVar.i();
                    swbVar.c = dxbVar;
                    return;
                }
                swbVar.m(this);
                swbVar.i();
                swbVar.c = dxbVar;
                return;
            }
            swbVar.c = izb.j0;
            return;
        }
        swbVar.m(this);
        iwbVar.e.append((char) 65533);
        swbVar.c = hybVar;
    }
}
