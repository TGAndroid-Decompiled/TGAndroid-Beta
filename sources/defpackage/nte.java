package defpackage;
public enum nte extends wue {
    public nte() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char i = yl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        gseVar.h(yl1Var.g('&', '<', 0));
                        return;
                    } else {
                        gseVar.g(new yre());
                        return;
                    }
                }
                gseVar.a(wue.s);
                return;
            }
            gseVar.a(wue.d);
            return;
        }
        gseVar.m(this);
        yl1Var.a();
        gseVar.f((char) 65533);
    }
}
