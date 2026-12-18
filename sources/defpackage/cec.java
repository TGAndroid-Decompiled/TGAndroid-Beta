package defpackage;
public enum cec extends lfc {
    public cec() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char i = qm1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        vccVar.h(qm1Var.g('&', '<', 0));
                        return;
                    } else {
                        vccVar.g(new ncc());
                        return;
                    }
                }
                vccVar.a(lfc.s);
                return;
            }
            vccVar.a(lfc.d);
            return;
        }
        vccVar.m(this);
        qm1Var.a();
        vccVar.f((char) 65533);
    }
}
