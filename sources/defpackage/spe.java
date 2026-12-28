package defpackage;
public enum spe extends vre {
    public spe() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.m('-')) {
            fpeVar.f('-');
            fpeVar.a(vre.Q);
            return;
        }
        fpeVar.c = vre.f;
    }
}
