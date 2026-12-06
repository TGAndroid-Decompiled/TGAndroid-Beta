package defpackage;
public enum l2c extends m4c {
    public l2c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.j()) {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
            return;
        }
        char d = pl1Var.d();
        k2c k2cVar = m4c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    w1cVar.f(d);
                    w1cVar.c = k2cVar;
                    return;
                }
                w1cVar.c = m4c.O;
                return;
            }
            w1cVar.f(d);
            w1cVar.c = m4c.N;
            return;
        }
        w1cVar.m(this);
        w1cVar.f((char) 65533);
        w1cVar.c = k2cVar;
    }
}
