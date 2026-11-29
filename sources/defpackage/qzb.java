package defpackage;
public enum qzb extends szb {
    public qzb() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char i = il1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (il1Var.o()) {
                        cxbVar.d(true);
                        cxbVar.c = szb.r;
                        return;
                    }
                    cxbVar.m(this);
                    cxbVar.f('<');
                    cxbVar.c = szb.a;
                    return;
                }
                cxbVar.a(szb.g0);
                return;
            }
            cxbVar.a(szb.n);
            return;
        }
        cxbVar.a(szb.h0);
    }
}
