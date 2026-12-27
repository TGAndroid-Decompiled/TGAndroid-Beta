package defpackage;
public enum jyd extends u0e {
    public jyd() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.m('/')) {
            eydVar.e();
            eydVar.a(u0e.H);
            return;
        }
        eydVar.f('<');
        eydVar.c = u0e.e;
    }
}
