package defpackage;
public enum pec extends hgc {
    public pec() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        mec mecVar = hgc.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            rdcVar.f(d);
                            rdcVar.c = mecVar;
                            return;
                        }
                        rdcVar.l(this);
                        rdcVar.c = hgc.a;
                        return;
                    }
                    rdcVar.f(d);
                    rdcVar.c = hgc.f;
                    return;
                }
                rdcVar.f(d);
                rdcVar.c = hgc.Y;
                return;
            }
            rdcVar.f(d);
            return;
        }
        rdcVar.m(this);
        rdcVar.f((char) 65533);
        rdcVar.c = mecVar;
    }
}
