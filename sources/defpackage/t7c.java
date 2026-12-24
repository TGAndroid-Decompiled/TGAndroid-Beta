package defpackage;
public enum t7c extends t9c {
    public t7c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
            return;
        }
        char d = rl1Var.d();
        r7c r7cVar = t9c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        d7cVar.f(d);
                        d7cVar.c = r7cVar;
                        return;
                    }
                    d7cVar.f(d);
                    d7cVar.c = t9c.f;
                    return;
                }
                d7cVar.c = t9c.O;
                return;
            }
            d7cVar.f(d);
            return;
        }
        d7cVar.m(this);
        d7cVar.f((char) 65533);
        d7cVar.c = r7cVar;
    }
}
