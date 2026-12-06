package defpackage;
public enum r2c extends m4c {
    public r2c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char i = pl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        w1cVar.h(pl1Var.g('-', '<', 0));
                        return;
                    }
                    w1cVar.l(this);
                    w1cVar.c = m4c.a;
                    return;
                }
                w1cVar.f(i);
                w1cVar.a(m4c.V);
                return;
            }
            w1cVar.f(i);
            w1cVar.a(m4c.T);
            return;
        }
        w1cVar.m(this);
        pl1Var.a();
        w1cVar.f((char) 65533);
    }
}
