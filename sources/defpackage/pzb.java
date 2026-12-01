package defpackage;
public enum pzb extends x1c {
    public pzb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '!') {
            if (d != '/') {
                hzbVar.h("<");
                wk1Var.q();
                hzbVar.c = x1c.f;
                return;
            }
            hzbVar.e();
            hzbVar.c = x1c.H;
            return;
        }
        hzbVar.h("<!");
        hzbVar.c = x1c.J;
    }
}
