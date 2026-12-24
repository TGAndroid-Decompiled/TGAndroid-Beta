package defpackage;
public enum r7c extends t9c {
    public r7c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
            return;
        }
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    d7cVar.h(rl1Var.g('-', '<', 0));
                    return;
                } else {
                    d7cVar.a(t9c.O);
                    return;
                }
            }
            d7cVar.f('-');
            d7cVar.a(t9c.M);
            return;
        }
        d7cVar.m(this);
        rl1Var.a();
        d7cVar.f((char) 65533);
    }
}
