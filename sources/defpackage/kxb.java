package defpackage;
public enum kxb extends szb {
    public kxb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d != '!') {
            if (d != '/') {
                cxbVar.h("<");
                il1Var.q();
                cxbVar.c = szb.f;
                return;
            }
            cxbVar.e();
            cxbVar.c = szb.H;
            return;
        }
        cxbVar.h("<!");
        cxbVar.c = szb.J;
    }
}
