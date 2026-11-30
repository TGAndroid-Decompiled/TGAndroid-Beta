package defpackage;
public enum jyb extends izb {
    public jyb() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        iwb iwbVar = swbVar.n;
        char d = kk1Var.d();
        hyb hybVar = izb.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    dxb dxbVar = izb.a;
                    if (d != '>') {
                        if (d != 65535) {
                            swbVar.m(this);
                            StringBuilder sb = iwbVar.e;
                            sb.append("--");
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
                swbVar.m(this);
                iwbVar.e.append('-');
                return;
            }
            swbVar.m(this);
            swbVar.c = izb.n0;
            return;
        }
        swbVar.m(this);
        StringBuilder sb2 = iwbVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        swbVar.c = hybVar;
    }
}
