package defpackage;
public enum l1c extends s1c {
    public l1c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            nzb nzbVar = s1c.a;
            if (d != '>') {
                if (d != 65535) {
                    czbVar.m(this);
                    czbVar.c = s1c.D0;
                    return;
                }
                czbVar.l(this);
                czbVar.j();
                czbVar.c = nzbVar;
                return;
            }
            czbVar.j();
            czbVar.c = nzbVar;
        }
    }
}
