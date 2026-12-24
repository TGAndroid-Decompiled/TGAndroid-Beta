package defpackage;
public enum rfc extends rhc {
    public rfc() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.j()) {
            bfcVar.l(this);
            bfcVar.c = rhc.a;
            return;
        }
        char d = on1Var.d();
        pfc pfcVar = rhc.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        bfcVar.f(d);
                        bfcVar.c = pfcVar;
                        return;
                    }
                    bfcVar.f(d);
                    bfcVar.c = rhc.f;
                    return;
                }
                bfcVar.c = rhc.R;
                return;
            }
            bfcVar.f(d);
            return;
        }
        bfcVar.m(this);
        bfcVar.f((char) 65533);
        bfcVar.c = pfcVar;
    }
}
