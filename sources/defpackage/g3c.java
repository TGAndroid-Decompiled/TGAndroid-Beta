package defpackage;
public enum g3c extends m4c {
    public g3c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        h2c h2cVar = m4c.a;
        if (d != '>') {
            if (d != 65535) {
                w1cVar.m(this);
                pl1Var.q();
                w1cVar.c = m4c.X;
                return;
            }
            w1cVar.l(this);
            w1cVar.c = h2cVar;
            return;
        }
        w1cVar.i.l = true;
        w1cVar.k();
        w1cVar.c = h2cVar;
    }
}
