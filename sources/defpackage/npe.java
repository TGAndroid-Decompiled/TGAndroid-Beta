package defpackage;
public enum npe extends vre {
    public npe() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        if (d != '!') {
            if (d != '/') {
                fpeVar.h("<");
                xl1Var.q();
                fpeVar.c = vre.f;
                return;
            }
            fpeVar.e();
            fpeVar.c = vre.K;
            return;
        }
        fpeVar.h("<!");
        fpeVar.c = vre.M;
    }
}
