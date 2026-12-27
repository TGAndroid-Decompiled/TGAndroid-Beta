package defpackage;
public enum ryd extends u0e {
    public ryd() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.m('-')) {
            eydVar.f('-');
            eydVar.a(u0e.Q);
            return;
        }
        eydVar.c = u0e.f;
    }
}
