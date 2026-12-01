package defpackage;
public enum nzb extends v1c {
    public nzb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '!') {
            if (d != '/') {
                fzbVar.h("<");
                wk1Var.q();
                fzbVar.c = v1c.f;
                return;
            }
            fzbVar.e();
            fzbVar.c = v1c.H;
            return;
        }
        fzbVar.h("<!");
        fzbVar.c = v1c.J;
    }
}
