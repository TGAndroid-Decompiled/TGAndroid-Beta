package defpackage;
public enum r1c extends x1c {
    public r1c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        szb szbVar = x1c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            hzbVar.j();
            hzbVar.c = szbVar;
            return;
        }
        hzbVar.j();
        hzbVar.c = szbVar;
    }
}
