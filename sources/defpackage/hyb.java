package defpackage;
public enum hyb extends p0c {
    public hyb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d != '!') {
            if (d != '/') {
                zxbVar.h("<");
                kk1Var.q();
                zxbVar.c = p0c.f;
                return;
            }
            zxbVar.e();
            zxbVar.c = p0c.H;
            return;
        }
        zxbVar.h("<!");
        zxbVar.c = p0c.J;
    }
}
