package defpackage;
public enum p0c extends v1c {
    public p0c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        qzb qzbVar = v1c.a;
        if (d != '>') {
            if (d != 65535) {
                fzbVar.m(this);
                wk1Var.q();
                fzbVar.c = v1c.X;
                return;
            }
            fzbVar.l(this);
            fzbVar.c = qzbVar;
            return;
        }
        fzbVar.i.l = true;
        fzbVar.k();
        fzbVar.c = qzbVar;
    }
}
