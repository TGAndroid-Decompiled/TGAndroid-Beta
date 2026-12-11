package defpackage;
public enum r3c extends a5c {
    public r3c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        k2cVar.h(rl1Var.g('&', '<', 0));
                        return;
                    } else {
                        k2cVar.g(new c2c());
                        return;
                    }
                }
                k2cVar.a(a5c.s);
                return;
            }
            k2cVar.a(a5c.d);
            return;
        }
        k2cVar.m(this);
        rl1Var.a();
        k2cVar.f((char) 65533);
    }
}
