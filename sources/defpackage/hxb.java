package defpackage;
public enum hxb extends szb {
    public hxb() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.m('/')) {
            cxbVar.e();
            cxbVar.a(szb.E);
            return;
        }
        cxbVar.f('<');
        cxbVar.c = szb.e;
    }
}
