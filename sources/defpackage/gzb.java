package defpackage;
public enum gzb extends p0c {
    public gzb() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        zxbVar.h(kk1Var.g('&', '<', 0));
                        return;
                    } else {
                        zxbVar.g(new rxb());
                        return;
                    }
                }
                zxbVar.a(p0c.s);
                return;
            }
            zxbVar.a(p0c.d);
            return;
        }
        zxbVar.m(this);
        kk1Var.a();
        zxbVar.f((char) 65533);
    }
}
