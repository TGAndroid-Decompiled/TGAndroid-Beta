package defpackage;
public enum i3c extends a5c {
    public i3c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        f3c f3cVar = a5c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            k2cVar.f(d);
                            k2cVar.c = f3cVar;
                            return;
                        }
                        k2cVar.l(this);
                        k2cVar.c = a5c.a;
                        return;
                    }
                    k2cVar.f(d);
                    k2cVar.c = a5c.f;
                    return;
                }
                k2cVar.f(d);
                k2cVar.c = a5c.V;
                return;
            }
            k2cVar.f(d);
            return;
        }
        k2cVar.m(this);
        k2cVar.f((char) 65533);
        k2cVar.c = f3cVar;
    }
}
