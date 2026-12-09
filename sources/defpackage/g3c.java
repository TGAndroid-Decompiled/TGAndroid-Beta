package defpackage;
public enum g3c extends g5c {
    public g3c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            q2cVar.l(this);
            q2cVar.c = g5c.a;
            return;
        }
        char d = ul1Var.d();
        e3c e3cVar = g5c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        q2cVar.f(d);
                        q2cVar.c = e3cVar;
                        return;
                    }
                    q2cVar.f(d);
                    q2cVar.c = g5c.f;
                    return;
                }
                q2cVar.c = g5c.O;
                return;
            }
            q2cVar.f(d);
            return;
        }
        q2cVar.m(this);
        q2cVar.f((char) 65533);
        q2cVar.c = e3cVar;
    }
}
