package defpackage;
public enum r0c extends x1c {
    public r0c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        szb szbVar = x1c.a;
        if (d != '>') {
            if (d != 65535) {
                hzbVar.m(this);
                wk1Var.q();
                hzbVar.c = x1c.X;
                return;
            }
            hzbVar.l(this);
            hzbVar.c = szbVar;
            return;
        }
        hzbVar.i.l = true;
        hzbVar.k();
        hzbVar.c = szbVar;
    }
}
