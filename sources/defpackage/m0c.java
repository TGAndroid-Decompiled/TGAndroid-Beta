package defpackage;
public enum m0c extends s1c {
    public m0c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        nzb nzbVar = s1c.a;
        if (d != '>') {
            if (d != 65535) {
                czbVar.m(this);
                wk1Var.q();
                czbVar.c = s1c.X;
                return;
            }
            czbVar.l(this);
            czbVar.c = nzbVar;
            return;
        }
        czbVar.i.l = true;
        czbVar.k();
        czbVar.c = nzbVar;
    }
}
