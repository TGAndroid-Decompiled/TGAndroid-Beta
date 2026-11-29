package defpackage;
public enum qxb extends szb {
    public qxb() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.j()) {
            cxbVar.l(this);
            cxbVar.c = szb.a;
            return;
        }
        char i = il1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    cxbVar.h(il1Var.g('-', '<', 0));
                    return;
                } else {
                    cxbVar.a(szb.O);
                    return;
                }
            }
            cxbVar.f('-');
            cxbVar.a(szb.M);
            return;
        }
        cxbVar.m(this);
        il1Var.a();
        cxbVar.f((char) 65533);
    }
}
