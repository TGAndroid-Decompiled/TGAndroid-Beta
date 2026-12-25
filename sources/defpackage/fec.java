package defpackage;
public enum fec extends hgc {
    public fec() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.j()) {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
            return;
        }
        char i = mn1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    rdcVar.h(mn1Var.g('-', '<', 0));
                    return;
                } else {
                    rdcVar.a(hgc.R);
                    return;
                }
            }
            rdcVar.f('-');
            rdcVar.a(hgc.P);
            return;
        }
        rdcVar.m(this);
        mn1Var.a();
        rdcVar.f((char) 65533);
    }
}
