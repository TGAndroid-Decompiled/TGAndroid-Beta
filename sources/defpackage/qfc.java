package defpackage;
public enum qfc extends rhc {
    public qfc() {
        super("ScriptDataEscapedDash", 22);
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
                    bfcVar.f(d);
                    bfcVar.c = pfcVar;
                    return;
                }
                bfcVar.c = rhc.R;
                return;
            }
            bfcVar.f(d);
            bfcVar.c = rhc.Q;
            return;
        }
        bfcVar.m(this);
        bfcVar.f((char) 65533);
        bfcVar.c = pfcVar;
    }
}
