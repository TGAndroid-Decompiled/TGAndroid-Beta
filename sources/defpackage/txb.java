package defpackage;
public enum txb extends szb {
    public txb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            cxbVar.e();
            cxbVar.h.append(il1Var.i());
            cxbVar.h("<" + il1Var.i());
            cxbVar.a(szb.R);
        } else if (il1Var.m('/')) {
            cxbVar.e();
            cxbVar.a(szb.P);
        } else {
            cxbVar.f('<');
            cxbVar.c = szb.L;
        }
    }
}
