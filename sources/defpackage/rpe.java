package defpackage;
public enum rpe extends vre {
    public rpe() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.m('-')) {
            fpeVar.f('-');
            fpeVar.a(vre.N);
            return;
        }
        fpeVar.c = vre.f;
    }
}
