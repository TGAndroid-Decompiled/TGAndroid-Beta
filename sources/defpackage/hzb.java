package defpackage;
public enum hzb extends s1c {
    public hzb() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.m('/')) {
            czbVar.e();
            czbVar.a(s1c.E);
            return;
        }
        czbVar.f('<');
        czbVar.c = s1c.e;
    }
}
