package defpackage;
public enum nfc extends rhc {
    public nfc() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.m('-')) {
            bfcVar.f('-');
            bfcVar.a(rhc.N);
            return;
        }
        bfcVar.c = rhc.f;
    }
}
