package defpackage;
public enum b8c extends t9c {
    public b8c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        y7c y7cVar = t9c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            d7cVar.f(d);
                            d7cVar.c = y7cVar;
                            return;
                        }
                        d7cVar.l(this);
                        d7cVar.c = t9c.a;
                        return;
                    }
                    d7cVar.f(d);
                    d7cVar.c = t9c.f;
                    return;
                }
                d7cVar.f(d);
                d7cVar.c = t9c.V;
                return;
            }
            d7cVar.f(d);
            return;
        }
        d7cVar.m(this);
        d7cVar.f((char) 65533);
        d7cVar.c = y7cVar;
    }
}
