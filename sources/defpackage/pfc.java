package defpackage;
public enum pfc extends rhc {
    public pfc() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.j()) {
            bfcVar.l(this);
            bfcVar.c = rhc.a;
            return;
        }
        char i = on1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    bfcVar.h(on1Var.g('-', '<', 0));
                    return;
                } else {
                    bfcVar.a(rhc.R);
                    return;
                }
            }
            bfcVar.f('-');
            bfcVar.a(rhc.P);
            return;
        }
        bfcVar.m(this);
        on1Var.a();
        bfcVar.f((char) 65533);
    }
}
