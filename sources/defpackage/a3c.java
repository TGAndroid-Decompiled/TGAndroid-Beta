package defpackage;
public enum a3c extends a5c {
    public a3c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
            return;
        }
        char d = rl1Var.d();
        y2c y2cVar = a5c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        k2cVar.f(d);
                        k2cVar.c = y2cVar;
                        return;
                    }
                    k2cVar.f(d);
                    k2cVar.c = a5c.f;
                    return;
                }
                k2cVar.c = a5c.O;
                return;
            }
            k2cVar.f(d);
            return;
        }
        k2cVar.m(this);
        k2cVar.f((char) 65533);
        k2cVar.c = y2cVar;
    }
}
