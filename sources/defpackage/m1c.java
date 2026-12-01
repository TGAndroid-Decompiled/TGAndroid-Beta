package defpackage;
public enum m1c extends s1c {
    public m1c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        nzb nzbVar = s1c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            czbVar.j();
            czbVar.c = nzbVar;
            return;
        }
        czbVar.j();
        czbVar.c = nzbVar;
    }
}
