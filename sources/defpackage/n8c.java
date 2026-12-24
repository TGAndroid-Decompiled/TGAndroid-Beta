package defpackage;
public enum n8c extends t9c {
    public n8c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        o7c o7cVar = t9c.a;
        if (d != '>') {
            if (d != 65535) {
                d7cVar.m(this);
                rl1Var.q();
                d7cVar.c = t9c.X;
                return;
            }
            d7cVar.l(this);
            d7cVar.c = o7cVar;
            return;
        }
        d7cVar.i.l = true;
        d7cVar.k();
        d7cVar.c = o7cVar;
    }
}
