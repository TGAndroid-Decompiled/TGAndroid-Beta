package defpackage;
public enum mec extends hgc {
    public mec() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char i = mn1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        rdcVar.h(mn1Var.g('-', '<', 0));
                        return;
                    }
                    rdcVar.l(this);
                    rdcVar.c = hgc.a;
                    return;
                }
                rdcVar.f(i);
                rdcVar.a(hgc.Y);
                return;
            }
            rdcVar.f(i);
            rdcVar.a(hgc.W);
            return;
        }
        rdcVar.m(this);
        mn1Var.a();
        rdcVar.f((char) 65533);
    }
}
