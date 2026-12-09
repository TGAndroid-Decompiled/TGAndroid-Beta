package defpackage;
public enum l3c extends g5c {
    public l3c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        q2cVar.h(ul1Var.g('-', '<', 0));
                        return;
                    }
                    q2cVar.l(this);
                    q2cVar.c = g5c.a;
                    return;
                }
                q2cVar.f(i);
                q2cVar.a(g5c.V);
                return;
            }
            q2cVar.f(i);
            q2cVar.a(g5c.T);
            return;
        }
        q2cVar.m(this);
        ul1Var.a();
        q2cVar.f((char) 65533);
    }
}
