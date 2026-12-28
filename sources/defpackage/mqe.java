package defpackage;
public enum mqe extends vre {
    public mqe() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char i = xl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        fpeVar.h(xl1Var.g('&', '<', 0));
                        return;
                    } else {
                        fpeVar.g(new xoe());
                        return;
                    }
                }
                fpeVar.a(vre.s);
                return;
            }
            fpeVar.a(vre.d);
            return;
        }
        fpeVar.m(this);
        xl1Var.a();
        fpeVar.f((char) 65533);
    }
}
