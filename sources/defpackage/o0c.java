package defpackage;
public enum o0c extends x1c {
    public o0c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        hzbVar.h(wk1Var.g('&', '<', 0));
                        return;
                    } else {
                        hzbVar.g(new zyb());
                        return;
                    }
                }
                hzbVar.a(x1c.s);
                return;
            }
            hzbVar.a(x1c.d);
            return;
        }
        hzbVar.m(this);
        wk1Var.a();
        hzbVar.f((char) 65533);
    }
}
