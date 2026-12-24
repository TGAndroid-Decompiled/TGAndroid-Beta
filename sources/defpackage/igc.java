package defpackage;
public enum igc extends rhc {
    public igc() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        char i = on1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        bfcVar.h(on1Var.g('&', '<', 0));
                        return;
                    } else {
                        bfcVar.g(new tec());
                        return;
                    }
                }
                bfcVar.a(rhc.s);
                return;
            }
            bfcVar.a(rhc.d);
            return;
        }
        bfcVar.m(this);
        on1Var.a();
        bfcVar.f((char) 65533);
    }
}
