package defpackage;
public enum o3c extends g5c {
    public o3c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l3c l3cVar = g5c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            q2cVar.f(d);
                            q2cVar.c = l3cVar;
                            return;
                        }
                        q2cVar.l(this);
                        q2cVar.c = g5c.a;
                        return;
                    }
                    q2cVar.f(d);
                    q2cVar.c = g5c.f;
                    return;
                }
                q2cVar.f(d);
                q2cVar.c = g5c.V;
                return;
            }
            q2cVar.f(d);
            return;
        }
        q2cVar.m(this);
        q2cVar.f((char) 65533);
        q2cVar.c = l3cVar;
    }
}
