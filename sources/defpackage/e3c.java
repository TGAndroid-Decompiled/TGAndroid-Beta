package defpackage;
public enum e3c extends g5c {
    public e3c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            q2cVar.l(this);
            q2cVar.c = g5c.a;
            return;
        }
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    q2cVar.h(ul1Var.g('-', '<', 0));
                    return;
                } else {
                    q2cVar.a(g5c.O);
                    return;
                }
            }
            q2cVar.f('-');
            q2cVar.a(g5c.M);
            return;
        }
        q2cVar.m(this);
        ul1Var.a();
        q2cVar.f((char) 65533);
    }
}
