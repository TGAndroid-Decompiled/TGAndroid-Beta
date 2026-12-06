package defpackage;
public enum k2c extends m4c {
    public k2c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.j()) {
            w1cVar.l(this);
            w1cVar.c = m4c.a;
            return;
        }
        char i = pl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    w1cVar.h(pl1Var.g('-', '<', 0));
                    return;
                } else {
                    w1cVar.a(m4c.O);
                    return;
                }
            }
            w1cVar.f('-');
            w1cVar.a(m4c.M);
            return;
        }
        w1cVar.m(this);
        pl1Var.a();
        w1cVar.f((char) 65533);
    }
}
