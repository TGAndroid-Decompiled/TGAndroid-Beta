package defpackage;
public enum t2c extends m4c {
    public t2c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        r2c r2cVar = m4c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        w1cVar.f(d);
                        w1cVar.c = r2cVar;
                        return;
                    }
                    w1cVar.l(this);
                    w1cVar.c = m4c.a;
                    return;
                }
                w1cVar.f(d);
                w1cVar.c = m4c.V;
                return;
            }
            w1cVar.f(d);
            w1cVar.c = m4c.U;
            return;
        }
        w1cVar.m(this);
        w1cVar.f((char) 65533);
        w1cVar.c = r2cVar;
    }
}
