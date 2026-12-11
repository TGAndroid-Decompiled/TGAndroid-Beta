package defpackage;
public enum f3c extends a5c {
    public f3c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        k2cVar.h(rl1Var.g('-', '<', 0));
                        return;
                    }
                    k2cVar.l(this);
                    k2cVar.c = a5c.a;
                    return;
                }
                k2cVar.f(i);
                k2cVar.a(a5c.V);
                return;
            }
            k2cVar.f(i);
            k2cVar.a(a5c.T);
            return;
        }
        k2cVar.m(this);
        rl1Var.a();
        k2cVar.f((char) 65533);
    }
}
