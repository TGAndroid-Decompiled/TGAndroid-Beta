package defpackage;
public enum p1c extends v1c {
    public p1c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        qzb qzbVar = v1c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            fzbVar.j();
            fzbVar.c = qzbVar;
            return;
        }
        fzbVar.j();
        fzbVar.c = qzbVar;
    }
}
