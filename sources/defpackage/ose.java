package defpackage;
public enum ose extends wue {
    public ose() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        if (d != '!') {
            if (d != '/') {
                gseVar.h("<");
                yl1Var.q();
                gseVar.c = wue.f;
                return;
            }
            gseVar.e();
            gseVar.c = wue.K;
            return;
        }
        gseVar.h("<!");
        gseVar.c = wue.M;
    }
}
