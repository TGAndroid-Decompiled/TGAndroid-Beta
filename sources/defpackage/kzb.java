package defpackage;
public enum kzb extends s1c {
    public kzb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d != '!') {
            if (d != '/') {
                czbVar.h("<");
                wk1Var.q();
                czbVar.c = s1c.f;
                return;
            }
            czbVar.e();
            czbVar.c = s1c.H;
            return;
        }
        czbVar.h("<!");
        czbVar.c = s1c.J;
    }
}
