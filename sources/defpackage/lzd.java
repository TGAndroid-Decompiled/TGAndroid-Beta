package defpackage;
public enum lzd extends u0e {
    public lzd() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char i = in1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        eydVar.h(in1Var.g('&', '<', 0));
                        return;
                    } else {
                        eydVar.g(new wxd());
                        return;
                    }
                }
                eydVar.a(u0e.s);
                return;
            }
            eydVar.a(u0e.d);
            return;
        }
        eydVar.m(this);
        in1Var.a();
        eydVar.f((char) 65533);
    }
}
