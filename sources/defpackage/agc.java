package defpackage;
public enum agc extends rhc {
    public agc() {
        super("ScriptDataDoubleEscapedLessthanSign", 31);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.m('/')) {
            bfcVar.f('/');
            bfcVar.e();
            bfcVar.a(rhc.Z);
            return;
        }
        bfcVar.c = rhc.V;
    }
}
