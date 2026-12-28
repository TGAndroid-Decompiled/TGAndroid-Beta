package defpackage;
public enum kpe extends vre {
    public kpe() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.m('/')) {
            fpeVar.e();
            fpeVar.a(vre.H);
            return;
        }
        fpeVar.f('<');
        fpeVar.c = vre.e;
    }
}
