package defpackage;
public enum ofc extends rhc {
    public ofc() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.m('-')) {
            bfcVar.f('-');
            bfcVar.a(rhc.Q);
            return;
        }
        bfcVar.c = rhc.f;
    }
}
