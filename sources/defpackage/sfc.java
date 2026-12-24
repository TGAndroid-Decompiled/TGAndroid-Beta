package defpackage;
public enum sfc extends rhc {
    public sfc() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            bfcVar.e();
            bfcVar.h.append(on1Var.i());
            bfcVar.h("<" + on1Var.i());
            bfcVar.a(rhc.U);
        } else if (on1Var.m('/')) {
            bfcVar.e();
            bfcVar.a(rhc.S);
        } else {
            bfcVar.f('<');
            bfcVar.c = rhc.O;
        }
    }
}
