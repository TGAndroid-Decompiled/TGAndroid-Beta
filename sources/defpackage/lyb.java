package defpackage;
public enum lyb extends izb {
    public lyb() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = iwbVar.e;
                        sb.append("--!");
                        sb.append(d);
                        swbVar.c = hybVar;
                        return;
                    }
                    swbVar.l(this);
                    swbVar.i();
                    swbVar.c = dxbVar;
                    return;
                }
                swbVar.i();
                swbVar.c = dxbVar;
                return;
            }
            iwbVar.e.append("--!");
            swbVar.c = izb.l0;
            return;
        }
        swbVar.m(this);
        StringBuilder sb2 = iwbVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        swbVar.c = hybVar;
    }
}
