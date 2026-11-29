package defpackage;
public enum jyb extends szb {
    public jyb() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char i = il1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        cxbVar.h(il1Var.g('&', '<', 0));
                        return;
                    } else {
                        cxbVar.g(new uwb());
                        return;
                    }
                }
                cxbVar.a(szb.s);
                return;
            }
            cxbVar.a(szb.d);
            return;
        }
        cxbVar.m(this);
        il1Var.a();
        cxbVar.f((char) 65533);
    }
}
