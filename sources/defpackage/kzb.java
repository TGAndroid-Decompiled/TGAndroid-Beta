package defpackage;
public enum kzb extends v1c {
    public kzb() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.m('/')) {
            fzbVar.e();
            fzbVar.a(v1c.E);
            return;
        }
        fzbVar.f('<');
        fzbVar.c = v1c.e;
    }
}
