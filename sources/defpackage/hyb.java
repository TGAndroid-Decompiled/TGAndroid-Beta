package defpackage;
public enum hyb extends izb {
    public hyb() {
        super("Comment", 46);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        iwb iwbVar = swbVar.n;
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    iwbVar.e.append(kk1Var.g('-', 0));
                    return;
                }
                swbVar.l(this);
                swbVar.i();
                swbVar.c = izb.a;
                return;
            }
            swbVar.a(izb.l0);
            return;
        }
        swbVar.m(this);
        kk1Var.a();
        iwbVar.e.append((char) 65533);
    }
}
